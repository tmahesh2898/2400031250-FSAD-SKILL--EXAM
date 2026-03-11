package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Scanner;

public class ClientDemo {

public static void main(String[] args) {

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Scanner sc = new Scanner(System.in);

System.out.println("1.Insert Service");
System.out.println("2.Update Service Name & Status");

int choice = sc.nextInt();

if(choice==1)
{
Service s = new Service();

sc.nextLine();

System.out.println("Enter Service Name:");
s.setName(sc.nextLine());

System.out.println("Enter Date:");
s.setDate(sc.nextLine());

System.out.println("Enter Status:");
s.setStatus(sc.nextLine());

Transaction tx = session.beginTransaction();

session.save(s);

tx.commit();

System.out.println("Service Inserted Successfully");
}

else if(choice==2)
{
System.out.println("Enter ID:");
int id=sc.nextInt();

sc.nextLine();

System.out.println("Enter New Name:");
String name=sc.nextLine();

System.out.println("Enter New Status:");
String status=sc.nextLine();

Transaction tx=session.beginTransaction();

String hql="update Service set name=:name,status=:status where id=:id";

Query q=session.createQuery(hql);

q.setParameter("name",name);
q.setParameter("status",status);
q.setParameter("id",id);

int result=q.executeUpdate();

tx.commit();

System.out.println("Records Updated:"+result);
}

session.close();
sf.close();

}
}