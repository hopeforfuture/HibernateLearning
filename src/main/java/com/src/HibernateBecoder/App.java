package com.src.HibernateBecoder;

import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	SessionFactory factory = HibernateUtil.getSessionFactory();
    	Session session = factory.openSession();
    	
    	Student s1 = new Student();
    	s1.setName("Raj Kumar");
    	s1.setEmail("rak.kumar@gmail.com");
    	s1.setAddress("Electronic City");
    	s1.setCollegeName("JNTU");
    	
    	/*Employee e1 = new Employee();
    	e1.setEmpName("Stuart");
    	e1.setEmail("stuart@gmail.com");
    	e1.setJoiningDate(LocalDate.parse("2023-09-09"));
    	e1.setSalary(700.00);
    	e1.setStatus(true);*/
    	
    	Transaction transaction = session.beginTransaction();
    	session.persist(s1);
    	transaction.commit();
    	session.close();
    	factory.close();
        System.out.println(s1 + " object saved successfully");
    }
}
