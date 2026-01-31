package com.orm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.*;

import com.orm.entity.Student;

public class HqlMain {

	public static <R> void main(String[] args) {

		SessionFactory factory = new Configuration().configure("com/orm/hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction txn = session.beginTransaction();
		List<Student> students = new ArrayList<>();
		List<Student> students1 = new ArrayList<>();
		List<Object[]> questions = new ArrayList<>();
		int count = 0, count1 = 0;

		// OneToMany

//		Question question1 = new Question();
//		question1.setQuestionId(101);
//		question1.setQuestion("What is your name");
//
//		Question question2 = new Question();
//		question2.setQuestionId(102);
//		question2.setQuestion("What is your Address");
//
//		Answer answer1 = new Answer();
//		answer1.setAnswerId(1);
//		answer1.setAnswer("ABC");
//		answer1.setQuestion(question1);
//
//		Answer answer2 = new Answer();
//		answer2.setAnswerId(2);
//		answer2.setAnswer("CFG");
//		answer2.setQuestion(question1);
//
//		Answer answer3 = new Answer();
//		answer3.setAnswerId(3);
//		answer3.setAnswer("kkkkkkkkkkkkkkk");
//		answer3.setQuestion(question2);
//
//		List<Answer> ansList1 = new ArrayList<>();
//		ansList1.add(answer1);
//		ansList1.add(answer2);
//
//		List<Answer> ansList2 = new ArrayList<>();
//		ansList2.add(answer3);
//
//		question1.setAnswers(ansList1);
//		question2.setAnswers(ansList2);
//
//		session.save(question1);
//		session.save(question2);
//		System.out.println("Question create : ");

		// HQL
		String str = "from Student";
		Query<R> query = session.createQuery(str);
		students = (List<Student>) query.getResultList();
		students.forEach(System.out::println);

		System.out.println("****************************");

		String str1 = "from Student where city =:city";

		Query query1 = session.createQuery(str1);
		query1.setParameter("city", "Malatwadi");
		students1 = query1.getResultList();
//		students1.forEach(System.out::println);

		System.out.println("******************************");

		String deleteStr = "Delete from Student where id=:id";
		Query query2 = session.createQuery(deleteStr);
		query2.setParameter("id", 104);
		count = query2.executeUpdate();
		System.out.println(count + " record delete successfully");

		System.out.println("******************************");

		String updateStr = "update Student set name=:name,city=:city where id=:id";
		Query query3 = session.createQuery(updateStr);
		query3.setParameter("id", 109);
		query3.setParameter("name", "Maya Patil");
		query3.setParameter("city", "Malatwadi");
		count1 = query3.executeUpdate();
		System.out.println(count1 + " record update successfully");

		System.out.println("******************************");

		String joinQuery = "Select q.questionId, q.question, a.answer from Question as q INNER JOIN q.answers as a ";
		Query query4 = session.createQuery(joinQuery);
		questions = query4.getResultList();
		System.out.println("Size of list is : " + questions.size());
		for (Object[] arr : questions) {
			System.out.println(Arrays.toString(arr));
		}

		System.out.println("************Criteria******************");

		Criteria criteria = session.createCriteria(Student.class);

		criteria.add(Restrictions.eq("name", "Deepak Patil"));

		List<Student> studd = criteria.list();

		for (Student st : studd) {
			System.out.println(st.getName() + "  " + st.getCertificate().getCourse());
		}

		txn.commit();
		session.close();
		factory.close();
	}

}
