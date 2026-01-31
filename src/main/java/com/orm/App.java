package com.orm;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.orm.entity.Address;
import com.orm.entity.Student;

public class App {
	public static void main(String[] args) throws IOException, FileNotFoundException {
		System.out.println("************************************************");
		System.out.println("*** Welcome To Sample Hibernate Project ********");
		System.out.println("************************************************");

		Configuration configuration = new Configuration();
		configuration.configure("com/orm/hibernate.cfg.xml");
		SessionFactory factory = configuration.buildSessionFactory();
		Session session = factory.openSession();
		Transaction txn = session.beginTransaction();

		// Creating Student

//		Student st = new Student();
//		st.setId(104);
//		st.setName("Sachin Patil");
//		st.setCity("Kolhapur");
//		System.out.println("Student is : " + st);
//
//		Address address = new Address();
//		address.setStreet("Manko Gally");
//		address.setCity("Kolhapur");
//		address.setOpen(true);
//		address.setX(9895.265);
//		address.setAddedDate(new Date());
//
//		FileInputStream fis = new FileInputStream("src/main/java/pic.png");
//		byte[] data = new byte[fis.available()];
//		fis.read(data);
//		address.setImage(data);
//
//		System.out.println("Address is : " + address);
//
//		session.save(st);
//		session.save(address);

		// get() / load() data

//		Student studet = session.get(Student.class, 103);
//		System.out.println("Found student : " + studet.getName());
//
//		Student studet1 = session.get(Student.class, 103);
//		System.out.println("Found student : " + studet1.getName());

		Student student = session.load(Student.class, 101);
		System.out.println("Found student : " + student);
		
		

		txn.commit();
		session.close();

//		System.out.println("Data stored in DB successfully......");

//		System.out.println(factory);
//		System.out.println(factory.isClosed());

	}
}
