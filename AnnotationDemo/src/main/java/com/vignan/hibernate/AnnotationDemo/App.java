package com.vignan.hibernate.AnnotationDemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        try {
            System.out.print("How many employees to insert? ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            for (int i = 0; i < n; i++) {
                System.out.println("Employee " + (i+1));
                System.out.print("First Name: ");
                String first = sc.nextLine();
                System.out.print("Last Name: ");
                String last = sc.nextLine();

                Employee e = new Employee(first, last);
                session.persist(e); // inserts into MySQL
            }

            tx.commit();
            System.out.println("Employees inserted successfully!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
            sc.close();
        }
    }
}