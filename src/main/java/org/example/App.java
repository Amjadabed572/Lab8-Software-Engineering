package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 * Entry point. Opens a Hibernate session, populates the seed data,
 * and prints the four required listings.
 */
public class App {

    public static void main(String[] args) {
        SessionFactory factory = null;
        Session session = null;
        Transaction tx = null;
        try {
            factory = HibernateUtil.buildSessionFactory();
            session = factory.openSession();
            tx = session.beginTransaction();

            SeedData.populate(session);

            Printer.printAllCourses(session);
            Printer.printAllStudents(session);
            Printer.printClassesPerCourse(session);
            Printer.printAllLecturers(session);

            tx.commit();
            System.out.println();
            System.out.println("Done. All data committed.");
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            System.err.println("Error - changes have been rolled back.");
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
            if (factory != null) factory.close();
        }
    }
}
