package com.hibernate.nazi.DemoHibernate;

import java.util.List;
import java.util.Random;

import org.hibernate.Session;
import org.hibernate.*;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.query.sql.internal.SQLQueryParser;



/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class).buildSessionFactory();

        //SessionFactory sf = conf.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        Random r = new Random();
//        for(int i=2;i<=50;i++) {
//        	Student s = new Student();
//        	s.setName("Name "+i);
//        	s.setMarks(r.nextInt(100));
//        	session.save(s);
        
//        }
        Query q = session.createQuery("from Student");
        Query q1 = session.createQuery("from Student where marks>50");
        List<Student> students = q1.list();
        for(Student s :students) {
        	System.out.println(s.toString());
        }
        Query q2 = session.createQuery("from Student where id=7");
        Student student = (Student)q2.uniqueResult();
        System.out.println(student.toString());
        Query q3 = session.createQuery("select id, name, marks from Student where marks>60");
        List<Object[]> studs = (List<Object[]>) q3.list();
        for(Object[] s:studs) {
        	System.out.println(s[0]+" : "+s[1]+" : "+s[2]);
        }
        int b=60;
        Query q4 = session.createQuery("select sum(marks) from Student s where s.marks>:b");
        q4.setParameter("b",b);
        Long marks=(Long) q4.uniqueResult();
        System.out.println(marks);
        
       // SQLQuery query = session.createSQLQuery("select * from student where marks>60");
        //query.addEntity(Student.class)
        //List<Student> students = query.list();
        
        tx.commit();
        
        
    }
}
