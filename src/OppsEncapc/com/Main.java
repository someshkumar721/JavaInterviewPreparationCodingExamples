package OppsEncapc.com;

public class Main {

	public static void main(String[] args) {
		
		Student s = new Student();
		s.setSid(1);
		s.setSname("Somesh");
		s.setSage(25);
		s.setSqual("Mba");
		
		System.out.println("Student details--"+s.getSid()+"--"+s.getSname()+"--"+s.getSage()+"--"+s.getSqual());

	}

}
