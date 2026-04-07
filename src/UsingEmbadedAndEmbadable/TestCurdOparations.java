package UsingEmbadedAndEmbadable;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class TestCurdOparations {

	public static void mainGetid(String[] args) {
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		
		Products p = (Products) s.get(Products.class, 1);
		System.out.println(p.getPname()+"--"+p.getPtype()+"--"+p.getPp().getPexp()+"--"+p.getPp().getPqun());

	}

	public static void mainUpdate(String[] args) {
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Products p = (Products) s.get(Products.class, 1);
		p.setPtype("Avg");
		
		s.update(p);
		t.commit();
		s.close();
		
	}
	
	public static void mainGetAll(String[] args) {
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		
		Query q = s.createQuery("from Products");
		List<Products> p = q.list();
		for(Products h:p)
		{
			System.out.println(h.getPname()+"--"+h.getPtype()+"--"+h.getPp().getPqun()+"--"+h.getPp().getPexp());
		}
	}
	
	public static void main(String[] args) {
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Products p = (Products) s.get(Products.class, 3);
		
		s.delete(p);
		t.commit();
		s.close();
	}
}
