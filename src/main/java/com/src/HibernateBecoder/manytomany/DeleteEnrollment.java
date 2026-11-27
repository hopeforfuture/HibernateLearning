package com.src.HibernateBecoder.manytomany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.src.HibernateBecoder.HibernateUtil;

public class DeleteEnrollment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(SessionFactory factory = HibernateUtil.getSessionFactory()) {
			Transaction tx = null;
	        try (Session session = factory.openSession()) {
	        	
	        	tx = session.beginTransaction();
	
	            int studentId = 1;
	            int courseId = 1;
	            
	            String hql = """
	            		DELETE FROM StudentCourse WHERE course.id = :courseId AND student.id = :studentId
	            		""";
	            
	            MutationQuery query =
                        session.createMutationQuery(hql);
	            
	            query.setParameter("courseId", courseId);
	            query.setParameter("studentId", studentId);
	            int deletedRows = query.executeUpdate();
	            tx.commit();
	            
	            if (deletedRows > 0) {
                    System.out.println(
                        "Enrollment removed successfully!"
                    );
                } else {
                    System.out.println(
                        "No enrollment found for the given student and course."
                    );
                }

	
	        } catch (Exception e) {
	        	if (tx != null && tx.isActive()) {
                    tx.rollback();
                }
	            e.printStackTrace();
	
	        } 
        }
	}

}
