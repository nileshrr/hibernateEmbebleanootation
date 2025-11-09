package com.example;

import java.beans.Transient;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    { //one project one session factory ,it is interface
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        //session object 
        SessionFactory factory = cfg.buildSessionFactory();
        
      //creating student object
        Student st = new Student();
		/*
		 * st.setId(103); st.setName("ridhi yadhav"); st.setCity("bhihar");
		 * System.out.println(st);
		 */
        
        //creating object of the Address
        Address add = new Address();
       add.setId(1);
       add.setCity("Shivajinagar");
       add.setStreet("street1");
       add.setIsfalse(true);
       add.setX(10);
        Session openSession = factory.openSession();
        
        Transaction tx = openSession.beginTransaction();
        
        openSession.save(tx);
        tx.commit();
        openSession.close();
       System.out.println(factory);
    }
}
