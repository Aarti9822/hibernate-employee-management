package com;

import java.util.List;

import com.entity.Employees;
import com.service.EmployeeService;

public class GetAllWhoseSalaryMoreThan {

	public static void main(String[] args) {
		EmployeeService service = new EmployeeService();

		List<Employees> topEmployees = service.getAllWhoseSalaryMoreThan(50000);

		for (Employees employee : topEmployees) {
			System.out.println(employee);
		}

	}

}
