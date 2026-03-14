
package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {
  SessionFactory sf = new Configuration().configure().addAnnotatedClass(Movie.class).buildSessionFactory();
  Session session = sf.openSession();
  Transaction tx = session.beginTransaction();

  Movie m = new Movie();
  m.setName("RRR");
  m.setDate("2026-03-14");
  m.setStatus("Released");
  session.save(m);

  Query q = session.createQuery("update Movie set name=?1, status=?2 where id=?3");
  q.setParameter(1,"Pushpa");
  q.setParameter(2,"Updated");
  q.setParameter(3,1);
  q.executeUpdate();

  tx.commit();
  session.close();
  sf.close();
 }
}
