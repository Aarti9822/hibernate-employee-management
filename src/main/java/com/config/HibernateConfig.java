package com.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Employee;
import com.entity.Employees;

public class HibernateConfig {

	public static SessionFactory getSessionFactory() {

		SessionFactory sessionFactory = null;

		try {
			Configuration cfg = new Configuration();
			cfg.configure(); // read or configure hibernate.cfg.xml
			cfg.addAnnotatedClass(Employee.class);
			cfg.addAnnotatedClass(Employees.class);
			
			sessionFactory = cfg.buildSessionFactory();

		} catch (Exception e) {
			//e.printStackTrace();
			System.out.println("something went wrong");
		}

		return sessionFactory;

	}

}
