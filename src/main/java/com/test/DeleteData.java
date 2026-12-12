package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteData {

	public static void main(String[] args) {

		Configuration cfg = new Configuration().configure();

		SessionFactory sf = cfg.buildSessionFactory();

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
		sf.close();
	}
}
