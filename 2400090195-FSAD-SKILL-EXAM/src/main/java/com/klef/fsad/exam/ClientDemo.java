package com.klef.fsad.exam;

import java.sql.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        insertTicket(sessionFactory);
        updateTicketWithHQL(sessionFactory, 101, "Updated Login Issue", "Resolved");
        fetchTicket(sessionFactory, 101);

        sessionFactory.close();
    }

    private static void insertTicket(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Ticket ticket = new Ticket(
                101,
                "Login Issue",
                Date.valueOf("2026-03-11"),
                "Open",
                "User is unable to login into the portal",
                "High"
        );

        session.save(ticket);
        tx.commit();
        session.close();
        System.out.println("Ticket inserted successfully using persistent object.");
    }

    private static void updateTicketWithHQL(SessionFactory sessionFactory, int id, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        String hql = "update Ticket set name = ?1, status = ?2 where id = ?3";
        Query<?> query = session.createQuery(hql);
        query.setParameter(1, newName);
        query.setParameter(2, newStatus);
        query.setParameter(3, id);

        int rows = query.executeUpdate();
        tx.commit();
        session.close();
        System.out.println(rows + " record(s) updated using HQL positional parameters.");
    }

    private static void fetchTicket(SessionFactory sessionFactory, int id) {
        Session session = sessionFactory.openSession();
        Ticket ticket = session.get(Ticket.class, id);
        if (ticket != null) {
            System.out.println("Updated Ticket Details:");
            System.out.println(ticket);
        } else {
            System.out.println("Ticket not found with ID: " + id);
        }
        session.close();
    }
}
