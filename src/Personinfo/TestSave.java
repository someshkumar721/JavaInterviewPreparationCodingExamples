package Personinfo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class TestSave {

	public static void main(String[] args) {
		
		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Adddata a = new Adddata();
		a.setAid(1);
		a.setPhadd("Esi");
		a.setPhloc("Hyd");
        a.setCadd("Arv colony");
        a.setCloc("Atp");
        
        s.save(a);
        t.commit();
        s.close();
	}

}
