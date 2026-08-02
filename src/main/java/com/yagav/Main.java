package com.yagav;

import com.yagav.entity.Student;
import com.yagav.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction transaction = session.beginTransaction();

        Student student = new Student(
                "Yagav",
                "yagav@gmail.com",
                8.9
        );

        session.persist(student);

        transaction.commit();

        System.out.println("Student Saved Successfully!");

        session.close();

        HibernateUtil.shutdown();
    }
}