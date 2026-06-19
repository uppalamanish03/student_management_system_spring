package com.example.studentmgnt;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.example.studentmgnt.Utillity;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc=new Scanner(System.in);
        SessionFactory sessionfactory=Utillity.getSessionFactory();
        Session session=sessionfactory.openSession();
        
        while(true) {
        	System.out.println("\n1.Insert");
            System.out.println("2.Display");
            System.out.println("3.Update");
            System.out.println("4.Delete");
            System.out.println("5.Exit");

            int choice = sc.nextInt();
            switch (choice) {
            case 1:
            	Students students=new Students();
            	String name,email;
            	int id,age;
            	System.out.println("Enter id");
            	id=sc.nextInt();
            	System.out.println("Enter age");
            	age=sc.nextInt();
            	System.out.println("Enter username");
            	name=sc.next();
            	System.out.println("Enter email");
            	email=sc.next();
            	students.setId(id);
                students.setName(name);
                students.setEmail(email);
                students.setAge(age);
                session.beginTransaction();
                session.persist(students);
                session.getTransaction().commit();
                System.out.println("Inserted succesfully");
                break;
            case 2:
            	List<Students> studentss=session.createQuery("from Students",Students.class).list();
            	for(Students s:studentss) {
            		System.out.println(s.getName()+" "+s.getAge()+" "+s.getEmail()+" ");
            	}
            	break;
            case 3:
            	System.out.println("student id");
            	int im=sc.nextInt();
            	Students s=session.get(Students.class,im);
            	System.out.println("enter age");
            	int ag=sc.nextInt();
            	s.setAge(ag);
            	session.beginTransaction();
                session.persist(s);
                session.getTransaction().commit();
                break;
            case 4:
            	System.out.println("ENter id to delete the student");
            	int imm=sc.nextInt();
            	Students mm=session.get(Students.class,imm);
            	session.beginTransaction();
            	if(mm!=null) {
            		session.remove(mm);
            	}
                session.getTransaction().commit();
                break;
            case 5:
            	session.close();
            	System.exit(0);
            	break;
            	
            }
        	
        }
        
         
    }
}
