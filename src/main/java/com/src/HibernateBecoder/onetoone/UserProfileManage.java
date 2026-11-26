package com.src.HibernateBecoder.onetoone;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.src.HibernateBecoder.HibernateUtil;

public class UserProfileManage {

    public static void main(String[] args) {

        SessionFactory factory =
                HibernateUtil.getSessionFactory();

        try (Session session = factory.openSession()) {

            Transaction tx = session.beginTransaction();

            try {

                Profile profile = new Profile();

                profile.setState("Karnataka");
                profile.setCity("Bengaluru");
                profile.setZipcode("560066");
                profile.setOccupation("Software QA Engineer");

                User user = new User();

                user.setName("Raghavendra S");
                user.setEmail("raghav@yahoo.com");
                user.setGender("M");
                user.setContact("9558173151");

                // Establish both sides of the relationship
                user.addProfile(profile);

                // Save User and Profile
                session.persist(user);

                tx.commit();

                System.out.println(
                    "User and Profile saved successfully."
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