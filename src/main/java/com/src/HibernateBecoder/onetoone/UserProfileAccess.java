package com.src.HibernateBecoder.onetoone;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.src.HibernateBecoder.HibernateUtil;

public class UserProfileAccess {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SessionFactory factory =
                HibernateUtil.getSessionFactory();

        try (Session session = factory.openSession()) {

            try {
            	User user = session.find(User.class, 1);
                if(user != null) {
                	Profile profile = user.getProfile();
                	System.out.println("User with Profile details: ");
                	System.out.println("Name: " + user.getName() + " Email: " + user.getEmail() + " Contact No: " + user.getContact() + 
                			" State: " + profile.getState() + " City: " + profile.getCity() + " Zipcode: " + profile.getZipcode() + 
                			" Occupation: " + profile.getOccupation());
                	
                }

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
            	factory.close();
            }
        }

        
	}

}
