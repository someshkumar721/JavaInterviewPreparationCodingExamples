package Suprefsub.com;

public class Two extends One {

	public void testone()
	{
		System.out.println("Two class method");
	}
	
	public static void main(String[] args) {
		
		One o;
		Two t = new Two();
		o=t;
		o.test();
	}
}
