package com.orm;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.orm.entity.Certificate;
import com.orm.entity.Student;

public class EmbeddedMain {

	public static void main(String[] args) {

		Configuration configuration = new Configuration();
		configuration.configure("com/orm/hibernate.cfg.xml");
		SessionFactory factory = configuration.buildSessionFactory();
		Session session = factory.openSession();
		Transaction txn = session.beginTransaction();

//		Student st = new Student();
//		st.setId(107);
//		st.setName("Akshay Patil");
//		st.setCity("Kolhapur");
//
//		Certificate certi = new Certificate();
//		certi.setCourse("Hibernate");
//		certi.setDuration("4 months");
//
//		st.setCertificate(certi);
//
//		Student st1 = new Student();
//		st1.setId(108);
//		st1.setName("Raju Patil");
//		st1.setCity("Kolhapur");
//
//		Certificate certi1 = new Certificate();
//		certi1.setCourse("CLOUD");
//		certi1.setDuration("6 months");
//
//		st1.setCertificate(certi1);
//
//		session.save(st);
//		session.save(st1);

		Student std = session.get(Student.class, 107);

		System.out.println("Student is : "+ std);

		txn.commit();
		session.close();

	}

}
