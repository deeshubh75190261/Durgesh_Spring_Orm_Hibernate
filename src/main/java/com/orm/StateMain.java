package com.orm;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.orm.entity.Certificate;
import com.orm.entity.Student;

public class StateMain {

	public static void main(String[] args) {

		// Transient
		// Persistent
		// Detached
		// Removed

		SessionFactory factory = new Configuration().configure("com/orm/hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction txn = session.beginTransaction();

		// Creating student Object:
		Student student = new Student();
		student.setId(109);
		student.setName("Maya Patil");
		student.setCity("Kolhapur");
		student.setCertificate(new Certificate("FITTER", "1 year"));
		// student: Transient

		session.save(student);
		// student: Persistence - associate with session and Database

		student.setName("Mayappa Patil");
		txn.commit();

		session.close();
		// student: Detached

		student.setName("ANY");
		System.out.println("Student : " + student);

		// student: Removed - When you delete the student from Database
		// (First get the student and then delete student)

		factory.close();

	}

}
