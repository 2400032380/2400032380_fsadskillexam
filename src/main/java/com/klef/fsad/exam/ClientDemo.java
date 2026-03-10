package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");
  cfg.addAnnotatedClass(Payment.class);

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // INSERT RECORD
  Payment p = new Payment();
  p.setId(1);
  p.setName("Sindhu");
  p.setDate("2026-03-10");
  p.setStatus("Completed");
  p.setAmount(5000);

  session.save(p);

  tx.commit();
  System.out.println("Record Inserted Successfully");

  // DELETE USING HQL
  session.beginTransaction();

  Query q = session.createQuery("delete from Payment where id=:pid");
  q.setParameter("pid",1);

  int result = q.executeUpdate();

  session.getTransaction().commit();

  System.out.println(result + " Record Deleted");

  session.close();
  sf.close();
 }
}