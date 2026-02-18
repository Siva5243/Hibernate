package klu.com.hibernatedemo;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
        SessionFactory factory = null;
     Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        factory = cfg.buildSessionFactory();
        
        
        Session session = factory.openSession();
        session.beginTransaction();
        
        Student s1 = new Student(2,"Raju",21,"CSE");
        session.persist(s1);
        
        session.getTransaction().commit();
        
        
    }
}