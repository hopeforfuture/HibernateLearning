package com.src.HibernateBecoder;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.src.HibernateBecoder.onetomany.Department;
import com.src.HibernateBecoder.onetomany.Staff;
import com.src.HibernateBecoder.onetoone.User;
import com.src.HibernateBecoder.onetoone.Profile;
import com.src.HibernateBecoder.manytomany.*;


public class HibernateUtil {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {

        if (sessionFactory == null) {

            Configuration configuration = new Configuration();

            Properties properties = new Properties();

            properties.put(
            	    "jakarta.persistence.jdbc.driver",
            	    "org.mariadb.jdbc.Driver"
            	);

            	properties.put(
            	    "jakarta.persistence.jdbc.url",
            	    "jdbc:mariadb://localhost:3306/hibernate_db"
            	);

            	properties.put(
            	    "jakarta.persistence.jdbc.user",
            	    "root"
            	);

            	properties.put(
            	    "jakarta.persistence.jdbc.password",
            	    ""
            	);

            properties.put(
                "hibernate.show_sql",
                "false"
            );

            properties.put(
                "hibernate.format_sql",
                "true"
            );
            
            properties.put(
            	    "hibernate.dialect",
            	    "org.hibernate.dialect.MariaDBDialect"
            	);
            
            properties.put("hibernate.hbm2ddl.auto", "update");

            configuration.setProperties(properties);
            //configuration.addAnnotatedClass(Student.class);
            configuration.addAnnotatedClass(Employee.class);
            configuration.addAnnotatedClass(User.class);
            configuration.addAnnotatedClass(Profile.class);
            configuration.addAnnotatedClass(Department.class);
            configuration.addAnnotatedClass(Staff.class);
            configuration.addAnnotatedClass(Course.class);
            configuration.addAnnotatedClass(Student.class);
            configuration.addAnnotatedClass(StudentCourse.class);

            sessionFactory = configuration.buildSessionFactory();
        }

        return sessionFactory;
    }
}