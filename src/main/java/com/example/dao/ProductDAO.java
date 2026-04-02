package com.example.dao;

import com.example.model.Product;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

    // CREATE
    public void save(Product p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        s.save(p);

        t.commit();
        s.close();
    }

    // READ
    public Product get(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        Product p = s.get(Product.class, id);

        s.close();
        return p;
    }

    // UPDATE
    public void update(Product p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        s.update(p);

        t.commit();
        s.close();
    }

    // DELETE
    public void delete(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        Product p = s.get(Product.class, id);
        if (p != null) {
            s.delete(p);
        }

        t.commit();
        s.close();
    }
}