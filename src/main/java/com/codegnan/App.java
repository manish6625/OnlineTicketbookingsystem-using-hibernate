package com.codegnan;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.codegnan.entity.Booking;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	StandardServiceRegistry registry=null;
		SessionFactory sessionFactory=null;
		try {
			registry=(StandardServiceRegistry) new StandardServiceRegistryBuilder()
					.configure("hibernate.cfg.xml")
					.build();
			Metadata metadata=new MetadataSources(registry)
					.getMetadataBuilder()
					.build();
			sessionFactory=metadata
					.getSessionFactoryBuilder()
					.build();
			try(Session session=sessionFactory.openSession()){
				Transaction tx=null;
				try {
					tx=session.beginTransaction();
					Booking e1=new Booking(101,"malli","IT","12-02-2025");
					session.save(e1);
					tx.commit();
					System.out.println("Record created successfully");
					System.out.println(e1);
				}catch(Exception ex) {
					if(tx!=null) {
						tx.rollback();
					}
					System.out.println("Transaction Failed");
					ex.printStackTrace();
				}
			}
			
		}catch(Exception e) {
			System.out.println("Hibernate setup failed");
			e.printStackTrace();
		}
	}
}
		/*StandardServiceRegistry registry = null;
	       SessionFactory sessionFactory = null;
	       try {
	           // 1. Build the registry and metadata
	           registry = new StandardServiceRegistryBuilder()
	                   .configure("hibernate.cfg.xml")
	                   .build();
	           Metadata metadata = new MetadataSources(registry)
	                   .getMetadataBuilder()
	                   .build();
	           // 2. Build session factory
	           sessionFactory = metadata.getSessionFactoryBuilder().build();
	           // 3. Open session using try-with-resources
	           try (Session session = sessionFactory.openSession()) {
	               // 4. Retrieve employee by primary key
	               Employee emp = session.get(Employee.class, 101);
	               if (emp == null) {
	                   System.out.println("Employee Not Found");
	               } else {
	                   System.out.println("Employee Details");
	                   System.out.println("=======================");
	                   System.out.println("Employee ID      : " + emp.getId());
	                   System.out.println("Employee Name    : " + emp.getName());
	                   System.out.println("Department       : " + emp.getDepartment());
	                   System.out.println("Salary           : " + emp.getSalary());
	               }
	           } catch (Exception e) {
	               e.printStackTrace();
	           }
	       } catch (Exception e) {
	           e.printStackTrace();
	       } finally {
	           // Close resources
	           if (sessionFactory != null) {
	               sessionFactory.close();
	           }
	           if (registry != null) {
	               StandardServiceRegistryBuilder.destroy(registry);
	           }
	       }
    }
}*/
