package com;

import java.util.List;

import com.entity.Employee;
import com.service.EmployeeService;

public class GetAllInOrder {

	public static void main(String[] args) {
		EmployeeService  service=new EmployeeService();
		
		List<Employee> all = service.getAllInOrder();
		
		for (Employee employee : all) {
			System.out.println(employee);
		}

	}

}
