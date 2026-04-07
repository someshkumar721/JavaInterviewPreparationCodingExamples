package Oopspoly.com;

public class OverLodingA {

	
	public void test()
	{
		System.out.println("Hello");
	}
	
	public int add(int a, int b)
	{
		System.out.println("Adding two numbers--"+(a+b));
		
		return a+b;
	}
	
	public String test1(String d)
	{
		System.out.println("D: String "+d);
		
		return d;
	}
	public double div(double c, double d)
	{
		System.out.println("Divesioin two numbers--"+c/d);
		
		return c/d;
	}
}
