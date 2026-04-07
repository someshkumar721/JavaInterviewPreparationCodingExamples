package Immutable.com;

public class Main {

	public static void main(String[] args) {
		
		Department d = new Department("Admin");
		employe e = new employe(1, "Somesh", 85652.12,d);
		
		System.out.println(e);
		d.dname="Sdev";
		System.out.println("After changes--"+e);
		

	}

}
