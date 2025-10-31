package com.codegnan.controller;
		import java.util.List;

import com.codegnan.Exception.EmployeeNotFoundException;
import com.codegnan.model.Employee;
import com.codegnan.service.EmployeeService;
import com.codegnan.service.EmployeeServiceImpl;

		public class EmployeeController {

			public static void main(String[] args) {
				//adding a employee
				
				EmployeeService service = new EmployeeServiceImpl();
				service.addEmployee(new Employee(1,"Ravi",40000));
				service.addEmployee(new Employee(2,"Lavi",207600));
				service.addEmployee(new Employee(3,"Mavi",500430));
				service.addEmployee(new Employee(4,"Navi",60000));
				service.addEmployee(new Employee(5,"avi",70000));
				
				//System.out.println(service);
				
				//findall
				System.out.println("All Employees");
				List<Employee>employees = service.getAllEmployees();
				for(Employee emp: employees) {
					System.out.println(emp);
				}
				
				//findById
				System.out.println("Get Employee By Id: 2");
				try {
					Employee employee = service.getEmployee(2);
					System.out.println(employee);
				} catch (EmployeeNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				//update Employee
				System.out.println("Update employee with id 3");
				try {
					Employee updateEmployee=service.updateEmployee(new Employee(3,"Jyothi",500000));
					System.out.println(updateEmployee);
				} catch (EmployeeNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				//delete employee
				System.out.println("Delete Employee With id 1");
				try {
					service.deleteEmployee(1);
					System.out.println("Employee deleted successfully");
				} catch (EmployeeNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				System.out.println("After all operation all employeelist");
				System.out.println("All Employees");
				List<Employee>employee = service.getAllEmployees();
				for(Employee emp: employees) {
					System.out.println(emp);
				}
			}

		}

	


