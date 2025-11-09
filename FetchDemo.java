package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchDemo {
public static void main(String[] args) {
	Configuration cfg= new Configuration();
	cfg.configure("hibernate.cfg.xml");
	SessionFactory factoty=cfg.buildSessionFactory();
	Session session = factoty.openSession();
	
	//get student 103
	Student student = session.get(Student.class,103);
	System.out.println(student);
	session.close();
	factoty.close();
}
}
