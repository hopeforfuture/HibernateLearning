package com.src.HibernateBecoder.onetomany;
import com.src.HibernateBecoder.HibernateUtil;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class SaveStaff {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory =
                HibernateUtil.getSessionFactory();

        try (Session session = factory.openSession()) {

            Transaction tx = session.beginTransaction();

            try {
            	Department dept;
                dept = session.find(Department.class, 1);
                if(dept == null) {
                	dept = new Department();
                	dept.setName("IT");
                	session.persist(dept);
                }
                
                Staff s1 = new Staff();
                s1.setName("Manojit Nandi");
                s1.setEmail("manojit.nandi@in.com");
                s1.setContactno("8906789012");
                
                Staff s2 = new Staff();
                s2.setName("Sukesh Avula");
                s2.setEmail("sukesh.avula@in.com");
                s2.setContactno("7890454321");
                
                List<Staff> staffList = List.of(s1, s2);
                for(Staff s : staffList) {
                	//dept.addStaff(s);
                	// Save User and Profile
                	s.addDepartment(dept);
                    session.persist(s);
                }

                tx.commit();

                System.out.println(
                    "Staff saved successfully."
                );

            } catch (Exception e) {

                if (tx.isActive()) {
                    tx.rollback();
                }

                e.printStackTrace();
            }
        }

        factory.close();
	}

}
