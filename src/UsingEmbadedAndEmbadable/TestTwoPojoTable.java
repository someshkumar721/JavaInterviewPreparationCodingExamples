package UsingEmbadedAndEmbadable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.cfg.Configuration;

public class TestTwoPojoTable {

	public static void main(String[] args) {
		

		Configuration con = new AnnotationConfiguration().configure("hibernate.cgf.xml");
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Products p = new Products();
		p.setPid(1);
		p.setPname("Penut");
		p.setPtype("good");
		
		productPrice k = new productPrice();
		k.setPexp(120);
		k.setPqun("10kg");
		p.setPp(k);
		
		s.save(p);
		t.commit();
		s.close();

	}

}
