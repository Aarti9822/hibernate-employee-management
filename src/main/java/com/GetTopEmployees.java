package com;

import java.util.List;

import com.entity.Employee;
import com.service.EmployeeService;

public class GetTopEmployees {

	public static void main(String[] args) {
		EmployeeService  service=new EmployeeService();
		
		List<Employee> topEmployees = service.getTopEmployees(3);
		
		for (Employee employee : topEmployees) {
			System.out.println(employee);
		}

	}

}
