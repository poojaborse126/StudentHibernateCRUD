package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentCrudOperations {

	static Configuration cfg = new Configuration().configure();

	static SessionFactory sf = cfg.buildSessionFactory();

	public static void insertStudent() {

		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		Student s = new Student("Radha", "radha@gmail.com");
		session.save(s);
		transaction.commit();

		System.out.println("Data added Successfully...");
		session.close();
	}

	public static void updateStudent() {

		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		Student s = session.get(Student.class, 2);

		System.out.println("Details...");
		System.out.println(s);

		if (s != null) {

			s.setSname("Prajakta");
			s.setEmail("praju@gmail.com");

			session.saveOrUpdate(s);
			transaction.commit();

			System.out.println("Data Updated Successfully...");

		} else {

			transaction.rollback();
			System.out.println("Student Not Found...");
		}
		session.close();
	}

	public static void deleteStudent() {

		Session session = sf.openSession();
		Transaction transaction = session.beginTransaction();

		Student s = session.get(Student.class, 1);
		if (s != null) {

			session.delete(s);

			transaction.commit();
			System.out.println("Data Deleted Successfully...");

		} else {
			transaction.rollback();
			System.out.println("Student Not Found...");
		}
		session.close();
	}

	public static void selectStudent() {

		Session session = sf.openSession();

		Student s = session.get(Student.class, 1);

		System.out.println("Details...");
		System.out.println(s);
		session.close();
	}

	public static void main(String[] args) {
		StudentCrudOperations sco = new StudentCrudOperations();
		sco.insertStudent();
		sco.selectStudent();
		sco.updateStudent();
		sco.deleteStudent();
		sf.close();
	}
}
