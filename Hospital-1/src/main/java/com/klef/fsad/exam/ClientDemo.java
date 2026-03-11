package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();
  cfg.configure();

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert Record
  Hospital h = new Hospital();
  h.setName("Apollo Hospital");
  h.setDescription("Multi Specialty Hospital");
  h.setDate("11-03-2026");
  h.setStatus("Active");

  session.save(h);

  tx.commit();

  System.out.println("Record Inserted");

  // Fetch Record by ID

  Hospital h1 = session.get(Hospital.class,1);

  System.out.println("Hospital ID: "+h1.getId());
  System.out.println("Hospital Name: "+h1.getName());
  System.out.println("Description: "+h1.getDescription());
  System.out.println("Date: "+h1.getDate());
  System.out.println("Status: "+h1.getStatus());

  session.close();
  sf.close();

 }
}