package com.src.HibernateBecoder.manytomany;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.src.HibernateBecoder.HibernateUtil;

public class SaveCourse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory =
                HibernateUtil.getSessionFactory();

        Transaction transaction = null;

        try (Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            // Create Courses
            Course course1 =
                    new Course("ASP.NET CORE", "1 Months");

            Course course2 =
                    new Course("Spring Boot", "3 Months");

            Course course3 =
                    new Course("Java, spring boot and microservice", "6 Month");

            List<Course> courses = List.of(course1, course2, course3);
            
            for(Course course : courses) {
            	Long count = session.createQuery("select count(c) from Course c WHERE c.title = :title", Long.class)
			            .setParameter("title", course.getTitle())
			            .getSingleResult();
	
				if(count == 0) {
					session.persist(course);
					System.out.println(course.getTitle() + " record saved successfully");
				} else {
					System.out.println("Course with title " + course.getTitle() + " already exists");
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
