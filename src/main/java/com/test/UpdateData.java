package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateData {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

        Student s = session.get(Student.class, 1);

        System.out.println("Details...");
        System.out.println(s);

        if (s != null) {

            s.setSname("Raju");
            s.setEmail("raju@gmail.com");

            transaction.commit();

            System.out.println("Data Updated Successfully...");

        } else {

            transaction.rollback();
            System.out.println("Student Not Found...");
        }

        session.close();
        sf.close();
    }
}