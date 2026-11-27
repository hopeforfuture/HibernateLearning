package com.src.HibernateBecoder.manytomany;

import java.util.List;
import java.time.LocalDate;
import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.src.HibernateBecoder.HibernateUtil;

public class AssignCourseToStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory = HibernateUtil.getSessionFactory();
        
        Transaction transaction = null;

        try (Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            Student s1 = session.find(Student.class, 1);
            
            if (s1 == null) {
                throw new RuntimeException("Student not found");
            }
            
            List<Long> courseIds = Arrays.asList(1L, 6L, 7L);

            Query<Course> query = session.createQuery(
                "FROM Course c WHERE c.id IN (:ids)",
                Course.class
            );

            query.setParameterList("ids", courseIds);

            List<Course> courses = query.getResultList();
            
            for(var c : courses) {
            	Long count = session.createQuery("SELECT COUNT(sc) FROM StudentCourse AS sc WHERE sc.student.id = :student_id AND sc.course.id = :course_id", 
            			Long.class)
            			.setParameter("student_id", s1.getId())
            			.setParameter("course_id", c.getId())
            			.getSingleResult();
            	
            	if(count == 0) {
            		StudentCourse stdcs = new StudentCourse(c, LocalDate.now());
            		s1.addEnrollment(stdcs);
            		System.out.println(s1.getName() + " is assigned to the course " + c.getTitle());
            	} else {
            		System.out.println(s1.getName() + " is already assigned to the course " + c.getTitle());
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
