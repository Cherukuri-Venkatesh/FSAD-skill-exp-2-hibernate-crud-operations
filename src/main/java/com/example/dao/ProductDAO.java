package com.example.dao;

import com.example.entity.Product;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class ProductDAO 
{
    public void saveProduct(Product p) 
    {
        Transaction tx = null;
        try (Session session = HibernateUtil.getFactory().openSession()) 
        {
            tx = session.beginTransaction();
            session.save(p);
            tx.commit();
            System.out.println("Product saved successfully.");
        }
    }

    public Product getProduct(int id) 
    {
        try (Session session = HibernateUtil.getFactory().openSession()) 
        {
            return session.get(Product.class, id);
        }
    }

    public List<Product> getAllProducts() 
    {
        try (Session session = HibernateUtil.getFactory().openSession()) 
        {
            return session.createQuery("from Product", Product.class).list();
        }
    }

    public void updateProduct(Product p) 
    {
        Transaction tx = null;
        try (Session session = HibernateUtil.getFactory().openSession()) 
        {
            tx = session.beginTransaction();
            session.update(p);
            tx.commit();
            System.out.println("Product updated successfully.");
        }
    }

    public void deleteProduct(int id) 
    {
        Transaction tx = null;
        try (Session session = HibernateUtil.getFactory().openSession()) 
        {
            Product p = session.get(Product.class, id);
            if (p == null) 
            {
                System.out.println("Product not found.");
                return;
            }

            tx = session.beginTransaction();
            session.delete(p);
            tx.commit();
            System.out.println("Product deleted successfully.");
        }
    }
}
