package com.src.HibernateBecoder;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class GetStaffByDept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory =
                HibernateUtil.getSessionFactory();

        try (Session session = factory.openSession()) {

            Department dept = session.find(Department.class, 1);
            if(dept != null) {
            	System.out.println("Department Name: " + dept.getName());
            	List<Staff> staffList = dept.getStaffs();
            	for(var e : staffList) {
            		System.out.println("Name: " + e.getName() + " Email: " + e.getEmail() + " Contact no: " + e.getContactno());
            	}
            } else {
            	System.out.println("No data found");
            }
        }

        factory.close();
	}

}
