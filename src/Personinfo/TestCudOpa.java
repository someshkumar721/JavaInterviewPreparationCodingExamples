package Personinfo;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class TestCudOpa {

	public static void mainGetId(String[] args) {
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		
		Adddata a = (Adddata) s.get(Adddata.class,2);
		
		System.out.println(a.getPhadd()+"--"+a.getPhloc()+"--"+a.getCadd()+"--"+a.getCloc());
		 
	}

	public static void mainupdate(String[] args) {
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Adddata a = (Adddata) s.get(Adddata.class,2);
		
		a.setPhloc("Dmm");
		a.setCloc("Hdp");
		 
		s.update(a);
		t.commit();s.close();
		
	}
	
	public static void mainGetAll(String[] args) {
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		
		Query q=s.createQuery("from Adddata");
		
		List<Adddata> b=q.list();
		for(Adddata h:b)
		{
			System.out.println(h);
		}
	}
		
	public static void maina(String[] args) {
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Adddata a = (Adddata) s.get(Adddata.class,3);
		
		s.delete(a);
		t.commit();
		s.close();
		
	}
	
	}
	

