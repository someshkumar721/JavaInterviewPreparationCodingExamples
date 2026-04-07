package Composite;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class TestComp {
	
	public static void main(String[] args) {
		
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Comositedata c = new Comositedata();
		c.setPname("NANDU");
		c.setPage(25);
		c.setPqual("BSCN");
		
		CompositeAdd k = new CompositeAdd();
		k.setPadd("NDL");
		k.setPhadd("KLD");
		c.setCadd(k);
		
		s.save(c);
		t.commit();
		s.close();
		
		
	
	}

}
