package com.src.HibernateBecoder;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class FetchApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory = HibernateUtil.getSessionFactory();
		Session session = factory.openSession();
		Employee e = session.find(Employee.class, 1);
		System.out.println("Name: " + e.getEmpName() + " Email: " + e.getEmail() + " Salary: " + e.getSalary() + " Joining Date: " + e.getJoiningDate());
		
		List<Employee> employees = session.createQuery("FROM Employee", Employee.class).getResultList();
		System.out.println("List of employees");
		for(var e1 : employees) {
			System.out.println("Name: " + e1.getEmpName() + " Email: " + e1.getEmail() + " Salary: " + e1.getSalary() + " Joining Date: " + e1.getJoiningDate());
		}
		
		/*System.out.println("List of students");
		List<Student> students = session.createQuery("FROM Student", Student.class).list();
		for(var e2 : students) {
			System.out.println("Name: " + e2.getName() + " Email: " + e2.getEmail() + " Address: " + e2.getAddress() + " College Name: " + e2.getAddress());
		}*/
	}

}
