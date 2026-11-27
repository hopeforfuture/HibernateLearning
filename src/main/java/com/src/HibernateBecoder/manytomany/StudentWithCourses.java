package com.src.HibernateBecoder.manytomany;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.src.HibernateBecoder.HibernateUtil;

public class StudentWithCourses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(SessionFactory factory = HibernateUtil.getSessionFactory()) {
        
	        try (Session session = factory.openSession()) {
	
	            Student student = session.find(Student.class, 1);
	            if(student != null) {
	            	System.out.println("Name: " + student.getName() + " Email: " + student.getEmail());
	            	if(student.getEnrollments().size() == 0) {
	            		System.out.println("No enrollment data found.");
	            	} else {
	            		System.out.println("Enrollment details: ");
		            	for(StudentCourse sc : student.getEnrollments()) {
		            		System.out.println("Course name: " + sc.getCourse().getTitle() + " Duration: " + sc.getCourse().getDuration());
		            	}
	            	}
	            } else {
	            	System.out.println("No data found.");
	            }
	
	        } catch (Exception e) {
	
	            e.printStackTrace();
	
	        } 
        }
	}

}
