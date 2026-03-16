package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class HQLQueries {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();

System.out.println("Sort by price ASC");

Query<Product> q1 = session.createQuery("FROM Product ORDER BY price ASC",Product.class);
List<Product> list1 = q1.list();

for(Product p:list1)
System.out.println(p.getName()+" "+p.getPrice());

System.out.println("\nSort by price DESC");

Query<Product> q2 = session.createQuery("FROM Product ORDER BY price DESC",Product.class);
List<Product> list2 = q2.list();

for(Product p:list2)
System.out.println(p.getName()+" "+p.getPrice());

System.out.println("\nSort by quantity (highest first)");

Query<Product> q3 = session.createQuery("FROM Product ORDER BY quantity DESC",Product.class);
List<Product> list3 = q3.list();

for(Product p:list3)
System.out.println(p.getName()+" "+p.getQuantity());

System.out.println("\nPagination - first 3");

Query<Product> q4 = session.createQuery("FROM Product",Product.class);
q4.setFirstResult(0);
q4.setMaxResults(3);

for(Product p:q4.list())
System.out.println(p.getName());

System.out.println("\nPagination - next 3");

Query<Product> q5 = session.createQuery("FROM Product",Product.class);
q5.setFirstResult(3);
q5.setMaxResults(3);

for(Product p:q5.list())
System.out.println(p.getName());

System.out.println("\nCount total products");

Long count = (Long)session.createQuery("SELECT COUNT(*) FROM Product").uniqueResult();
System.out.println("Total products: "+count);

System.out.println("\nMin & Max price");

Object[] result = (Object[])session.createQuery(
"SELECT MIN(price),MAX(price) FROM Product").uniqueResult();

System.out.println("Min price: "+result[0]);
System.out.println("Max price: "+result[1]);

session.close();

}

}