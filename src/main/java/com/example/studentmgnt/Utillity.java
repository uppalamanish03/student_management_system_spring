package com.example.studentmgnt;

import org.hibernate.cfg.Configuration;

import org.hibernate.SessionFactory;

public class Utillity {
	private static SessionFactory sessionFactory= new Configuration().configure().addAnnotatedClass(Students.class).buildSessionFactory();
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	public static void shutDown() {
		sessionFactory.close();
	}

}
