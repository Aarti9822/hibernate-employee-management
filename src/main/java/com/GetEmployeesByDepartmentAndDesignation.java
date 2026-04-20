package com;

import java.util.List;

import com.entity.Employees;
import com.service.EmployeeService;

public class GetEmployeesByDepartmentAndDesignation {

	public static void main(String[] args) {
		EmployeeService  service=new EmployeeService();
		
		List<Employees> topEmployees = service.getEmployeesByDepartmentAndDesignation("IT","Developer");
		
		for (Employees employee : topEmployees) {
			System.out.println(employee);
		}

	}

}
