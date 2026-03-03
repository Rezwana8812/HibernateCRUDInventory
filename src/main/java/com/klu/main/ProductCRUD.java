package com.klu.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class ProductCRUD {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 500, 50);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully!");
    }
}