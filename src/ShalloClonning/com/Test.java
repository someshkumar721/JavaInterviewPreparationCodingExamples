package ShalloClonning.com;

public class Test {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Student s = new Student();
		
	    s.setSid(1);
	    s.setSname("Somesh");
	    s.setSage(25);
	    s.setSqual("Mba");
	    
	    System.out.println("Orginal object--"+s.getSid()+"--"+s.getSname()+"--"+s.getSage()+"--"+s.getSqual());
	    
	    Student s1=(Student)s.clone();
	    System.out.println("Cloned object--"+s.getSid()+"--"+s.getSname()+"--"+s.getSage()+"--"+s.getSqual());
     
	    System.out.println("After changes clone");
	    
	    s.setSname("Somesh kumar");
	    System.out.println("Orginal object--"+s.getSid()+"--"+s.getSname()+"--"+s.getSage()+"--"+s.getSqual());


	}

}
