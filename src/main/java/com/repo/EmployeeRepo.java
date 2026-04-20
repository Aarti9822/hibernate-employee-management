package com.repo;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;

import com.config.HibernateConfig;
import com.entity.Employee;
import com.entity.Employees;
import com.utility.UserResponse;

public class EmployeeRepo {

	SessionFactory sf = HibernateConfig.getSessionFactory();

	public Object getEmployeeById(int eid) {
		Session session = null;
		Object object = null;
		try {
			session = sf.openSession();
			Employee employee = session.get(Employee.class, eid);
			if (employee != null) {
				object = employee;
			} else {
				object = "Employee not exist for ID : " + eid;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return object;
	}

	public UserResponse deleteEmployeeById(int id) {
		UserResponse response = new UserResponse();

		try {
			Session sesssion = sf.openSession();
			Employee employee = sesssion.get(Employee.class, id);

			if (employee != null) {
				Transaction tr = sesssion.beginTransaction();
				sesssion.remove(employee);
				tr.commit();

				response.setStatudCode(200);
				response.setStatus("Success");
				response.setMessage("Employee Deleted");
			} else {
				response.setStatudCode(204);
				response.setStatus("Fail");
				response.setMessage("Employee Not Exist");
			}

		} catch (Exception e) {
			// e.printStackTrace();
			response.setStatudCode(500);
			response.setStatus("Fiail");
			response.setMessage("Something went wrong");
		}

		return response;

	}

	public List<Employee> getEmpByMultipleIds(List<Integer> list) {
		List<Employee> employees = null;
		try {

			Session session = sf.openSession();

			employees = session.byMultipleIds(Employee.class).multiLoad(list);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	public List<Employee> getAllEmployee() {
		List<Employee> employees = null;
		try {
			Session session = sf.openSession();

			Criteria criteria = session.createCriteria(Employee.class);
			employees = criteria.list();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	public List<Employee> getTopEmployees(int number) {
		List<Employee> employees = null;
		try {
			Session session = sf.openSession();

			Criteria criteria = session.createCriteria(Employee.class);
			criteria.setMaxResults(number);
			employees = criteria.list();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	public List<Employee> pagination(int records, int offset) {
		List<Employee> employees = null;
		try {
			Session session = sf.openSession();

			Criteria criteria = session.createCriteria(Employee.class);
			criteria.setFirstResult(offset);
			criteria.setMaxResults(records);
			employees = criteria.list();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	public List<Employee> getAllInOrder() {
		List<Employee> employees = null;
		try {
			Session session = sf.openSession();
			Criteria criteria = session.createCriteria(Employee.class);
			Order order = Order.desc("age");
			criteria.addOrder(order);
			employees = criteria.list();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	public List<Employees> getAllWhoseSalaryMoreThan(double salary) {
		List<Employees> employees = null;
		try {
			Session session = sf.openSession();
			Criteria criteria = session.createCriteria(Employees.class);
			
			//criteria.addOrder(Order.asc("salary"));
			criteria.add(Restrictions.gt("salary", salary));
			
			
			employees = criteria.list();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;

	}
	
	public List<Employees> getEmployeesByDepartmentAndDesignation(String dept, String designation) {
		List<Employees> employees = null;
		try {
			Session session = sf.openSession();
			Criteria criteria = session.createCriteria(Employees.class);
			
			SimpleExpression eqDept = Restrictions.eq("department", dept);
			SimpleExpression eqDesignation = Restrictions.eq("designation", designation);
			
			criteria.add(Restrictions.and(eqDept,eqDesignation));
			
			employees = criteria.list();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

}
