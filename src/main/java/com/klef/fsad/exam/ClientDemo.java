package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Library lib = new Library();
        lib.setName("Java Book");
        lib.setDescription("Core Java Concepts");
        lib.setStatus("Available");
        lib.setDate(new Date());

        session.save(lib);

        tx.commit();
        System.out.println("Record Inserted Successfully");

        // DELETE
        Transaction tx2 = session.beginTransaction();

        Library l = session.get(Library.class, lib.getId());

        if(l != null)
        {
            session.delete(l);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();

        session.close();
        sf.close();
    }
}