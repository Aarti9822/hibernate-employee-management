package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateConfig;
import com.entity.Employee;
import com.service.EmployeeService;
import com.utility.UserResponse;

public class Test {

	public static void main(String[] args) {
		EmployeeService service = new EmployeeService();
//
//		System.out.println("Hibernate...");
		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();

	Employee employee = new Employee("II", 38);
	session.save(employee);
		tr.commit();

		// Test >> service >> repo

//		Object object = service.getEmployeeById(2);
//		System.out.println(object);
//		

//		UserResponse  response = service.deleteEmployeeById(2);
//		System.out.println(response);
//		
//		System.out.println("done...");

	}

}
