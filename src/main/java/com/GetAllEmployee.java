package com;

import java.util.List;

import com.entity.Employee;
import com.service.EmployeeService;

public class GetAllEmployee {
	public static void main(String[] args) {
		EmployeeService service = new EmployeeService();

		List<Employee> employees = service.getAllEmployee();

		System.out.println(employees);
	}
}
