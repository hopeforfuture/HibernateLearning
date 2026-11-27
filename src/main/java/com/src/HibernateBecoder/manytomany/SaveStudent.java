package com.src.HibernateBecoder.manytomany;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.src.HibernateBecoder.HibernateUtil;

public class SaveStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory = HibernateUtil.getSessionFactory();
        
        Transaction transaction = null;

        try (Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            // Create Students
            Student student1 = new Student();
            student1.setName("Avoy");
            student1.setEmail("avoy@gmail.com");
            student1.setContact("9786543120");

            Student student2 = new Student();
            student2.setName("Mukesh");
            student2.setEmail("mukesh@gmail.com");
            student2.setContact("9874563211");
            
            List<Student> students = List.of(student1, student2);
            
            for(Student student : students) {
            	Long count = session.createQuery("select count(s) from Student s WHERE s.email = :email", Long.class)
            			            .setParameter("email", student.getEmail())
            			            .getSingleResult();
            	
            	if(count == 0) {
            		session.persist(student);
            		System.out.println(student.getName() + " record saved successfully");
            	} else {
            		System.out.println("Student with email " + student.getEmail() + " already exists");
            	}
            			
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            factory.close();
        }
	}

}
