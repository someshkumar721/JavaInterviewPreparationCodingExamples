package DeaoCloninig.com;

public class Test {
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		Student s = new Student();
		s.setSid(1);
		s.setSname("Somesh");
		s.setSage(25);
		
		Course c = new Course();
		c.setCid(1);
		c.setCname("Mba");
		c.setCdou("2Years");
		s.setCou(c);
		
		System.out.println("Original Object"+s.getSid()+"--"+s.getSname()+"--"+s.getSage()+"--"+s.getCou().getCid()
				+"--"+s.getCou().getCname()+"--"+s.getCou().getCdou());
		
		Student s1 =(Student) s.clone();
		System.out.println("Cloned Object"+s1.getSid()+"--"+s1.getSname()+"--"+s1.getSage()+"--"+s1.getCou().getCid()
				+"--"+s1.getCou().getCname()+"--"+s1.getCou().getCdou());
		
		System.out.println("After changes ");
		
		s.getCou().setCname("Mca");
		System.out.println("After changes  Objct"+s.getSid()+"--"+s.getSname()+"--"+s.getSage()+"--"+s.getCou().getCid()
				+"--"+s.getCou().getCname()+"--"+s.getCou().getCdou());
		
		
		
	}

}
