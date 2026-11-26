package com.src.HibernateBecoder.onetomany;

import org.hibernate.Session;
import com.src.HibernateBecoder.HibernateUtil;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class SaveDepartment {

    public static void main(String[] args) {

        SessionFactory factory =
                HibernateUtil.getSessionFactory();

        try (Session session = factory.openSession()) {

            Transaction tx = session.beginTransaction();

            try {

                String[] departments = {
                    "IT", "Sales", "Marketing",
                    "HR", "Finance", "Legal", "Audit"
                };

                for (String deptName : departments) {

                    Long count = session.createQuery(
                        "select count(d) from Department d " +
                        "where d.name = :name",
                        Long.class
                    )
                    .setParameter("name", deptName)
                    .getSingleResult();

                    if (count == 0) {

                        Department department = new Department();
                        department.setName(deptName);

                        session.persist(department);

                        System.out.println(
                            deptName + " department saved."
                        );

                    } else {

                        System.out.println(
                            deptName + " department already exists."
                        );
                    }
                }

                tx.commit();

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