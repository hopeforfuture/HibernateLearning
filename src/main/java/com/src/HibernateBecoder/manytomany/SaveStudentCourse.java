package com.src.HibernateBecoder.manytomany;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.time.LocalDate;

import org.hibernate.Session;
import com.src.HibernateBecoder.HibernateUtil;

public class SaveStudentCourse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory =
                HibernateUtil.getSessionFactory();

        Transaction transaction = null;

        try (Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            // Create Students
            Student student1 = new Student();
            student1.setName("Rahul");
            student1.setEmail("rahul@gmail.com");
            student1.setContact("9876543210");

            Student student2 = new Student();
            student2.setName("Amit");
            student2.setEmail("amit@gmail.com");
            student2.setContact("9876543211");

            // Create Courses
            Course course1 =
                    new Course("Java", "3 Months");

            Course course2 =
                    new Course("Spring Boot", "2 Months");

            Course course3 =
                    new Course("Hibernate", "1 Month");
            
            // IMPORTANT: Persist Courses first
            session.persist(course1);
            session.persist(course2);
            session.persist(course3);

            // Create Enrollment records
            StudentCourse enrollment1 =
                    new StudentCourse(course1, LocalDate.now());

            StudentCourse enrollment2 =
                    new StudentCourse(course2, LocalDate.now());

            StudentCourse enrollment3 =
                    new StudentCourse(course1, LocalDate.now());

            StudentCourse enrollment4 =
                    new StudentCourse(course3, LocalDate.now());

            // Associate enrollments with Students
            student1.addEnrollment(enrollment1);
            student1.addEnrollment(enrollment2);
            student2.addEnrollment(enrollment3);
            student2.addEnrollment(enrollment4);

            // Save Students
            session.persist(student1);
            session.persist(student2);

            transaction.commit();

            System.out.println(
                "Students, Courses and Enrollments saved successfully!"
            );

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
