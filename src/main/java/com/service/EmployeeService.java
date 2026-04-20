package com.service;

import java.util.Collections;
import java.util.List;

import com.entity.Employee;
import com.entity.Employees;
import com.repo.EmployeeRepo;
import com.utility.UserResponse;

public class EmployeeService {

	EmployeeRepo repo = new EmployeeRepo();

	public Object getEmployeeById(int eid) {
		Object object = repo.getEmployeeById(eid);
		return object;
	}

	public UserResponse deleteEmployeeById(int id) {

		UserResponse response = new UserResponse();
		if (id > 0) {
			response = repo.deleteEmployeeById(id);
			return response;
		} else {

			response.setStatudCode(400);
			response.setMessage("Fail");
			response.setMessage("Invalid ID");
		}
		return response;

	}

	public List<Employee> getEmpByMultipleIds(List<Integer> list) {

		if (!list.isEmpty()) {

			Collections.sort(list);

			if (list.get(0) > 0) {
				List<Employee> employees = repo.getEmpByMultipleIds(list);
				return employees;
			}
		}

		return null;
	}

	public List<Employee> getAllEmployee() {

		return repo.getAllEmployee();

	}

	public List<Employee> getTopEmployees(int number) {

		return repo.getTopEmployees(number);

	}

	public List<Employee> pagination(int records,int offset) {
		return repo.pagination(records,offset);
	}
	
	public List<Employee> getAllInOrder() {
		return repo.getAllInOrder();
	}
	
	public List<Employees> getAllWhoseSalaryMoreThan(double salary) {
		return repo.getAllWhoseSalaryMoreThan(salary);
	}
	
	public List<Employees> getEmployeesByDepartmentAndDesignation(String dept, String designation) {
		return repo.getEmployeesByDepartmentAndDesignation(dept,designation);
	}
}
