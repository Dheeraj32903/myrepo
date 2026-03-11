package com.klef.HQL;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;
import java.util.*;


public class demo {
public static void main(String args[]) {
	demo demo = new demo();
	//demo.adduser();
	//demo.displayuser();
	//demo.updatepositionalparam();
	//demo.deletepositionalparams();
	//demo.updatenamedparams();
	//demo.deletenamedparams();
	demo.aggregate();
	
	
}
public void adduser() {
	Configuration cfg = new Configuration();
	cfg.configure("hql.xml");
	SessionFactory sf = cfg.buildSessionFactory();
	Session session = sf.openSession();
	Transaction t = session.beginTransaction();
	User u = new User();
	u.setName("Loki");
	u.setContact("5431");
	u.setId(3);
	u.setEmail("mail@gmail.com");
	u.setPassword("*****");
	u.setMarks(100);
	session.persist(u);
	t.commit();
	session.close();
	sf.close();
	
}
public void displayuser() {
	Configuration cfg = new Configuration();
	cfg.configure("hql.xml");
	SessionFactory sf = cfg.buildSessionFactory();
	Session session = sf.openSession();
	String hql="from User";
	Query<User>qry=session.createQuery(hql, User.class);
	List<User> userlist=qry.getResultList();
	System.out.println( userlist.size());

	for(User user:userlist) {
		System.out.println(user.toString());
	}
	session.close();
	sf.close();
	
}
public void updatepositionalparam() {
	Configuration cfg = new Configuration();
	cfg.configure("hql.xml");
	SessionFactory sf = cfg.buildSessionFactory();
	Session session = sf.openSession();
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter id");
	int id=sc.nextInt();
	System.out.println("Enter marks");
	int marks=sc.nextInt();
	String hql="update User set marks=?2  where id=?1";
	Transaction t= session.beginTransaction();
	MutationQuery qry = session.createMutationQuery(hql);
qry.setParameter(1, id);
qry.setParameter(2, marks);
int n=qry.executeUpdate();
System.out.println(n+"updated successfully");
t.commit();
session.close();
sf.close();
sc.close();
}
public void deletepositionalparams() {
	Configuration cfg = new Configuration();
	cfg.configure("hql.xml");
	SessionFactory sf=cfg.buildSessionFactory();
	Session session = sf.openSession();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter id ");
	int id=sc.nextInt();
	Transaction t= session.beginTransaction();
	String hql="delete from User where id=?1";
	MutationQuery qry =session.createMutationQuery(hql);
	qry.setParameter(1, id);
	int n=qry.executeUpdate();
	System.out.println(n+"deleted");
	t.commit();
	session.close();
	sf.close();
	sc.close();
	}
public void updatenamedparams() {
	Configuration cfg = new Configuration();
	cfg.configure("hql.xml");
	SessionFactory sf=cfg.buildSessionFactory();
	Session session = sf.openSession();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter id ");
	int id=sc.nextInt();
	String name="tony";
	String password="telidu";
	Transaction t= session.beginTransaction();
	String hql="update User set marks=:v1,password=:v2 where id=:v3";
	MutationQuery qry=session.createMutationQuery(hql);
	qry.setParameter("v1", name);
	qry.setParameter("v2",password);
	qry.setParameter("v3", id);
	int n=qry.executeUpdate();
	if(n>0) {
		System.out.println(n+"updated ra");

	}else {
		System.out.println("id not found");
	}
	t.commit();
	session.close();
	sf.close();
	sc.close();
}
public void deletenamedparams() {
	Configuration cfg =new Configuration();
	cfg.configure("hql.xml");
	SessionFactory sf = cfg.buildSessionFactory();
	Session session = sf.openSession();
	Scanner sc = new Scanner(System.in);
	int id=sc.nextInt();
	Transaction t = session.beginTransaction();
	String hql="delete from User where id=:v";
	MutationQuery qry=session.createMutationQuery(hql);
	qry.setParameter("v", id);
	int n=qry.executeUpdate();
	if(n>0) {	
		System.out.println(n+"deleted");
	}else {
		System.out.println("id not found");
	}
	t.commit();
	session.close();
	sf.close();
	sc.close();
	
}
public void aggregate() {
	Configuration cfg =new Configuration();
	cfg.configure("hql.xml");
	SessionFactory sf = cfg.buildSessionFactory();
	Session session = sf.openSession();
	String hql="select count(*) from User";
	Query<Long> i =session.createQuery(hql,Long.class);
	Long total=i.getSingleResult();
	System.out.println(total);
	session.close();
	sf.close();
	
	
}
	}

