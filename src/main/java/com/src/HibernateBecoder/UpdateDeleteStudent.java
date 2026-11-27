package com.src.HibernateBecoder;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class UpdateDeleteStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory = HibernateUtil.getSessionFactory();
		Session session = factory.openSession();
		/*Student s = session.find(Student.class, 1);
		if(s != null) {
			s.setName("Goutham P S");
			s.setAddress("Karamangala, Karnataka");
			s.setCollegeName("Karnataka State University");
			Transaction ts = session.beginTransaction();
			session.persist(s);
			ts.commit();
		}*/
		System.out.println("Record updated successfully");
		session.close();
		factory.close();
	}

}
