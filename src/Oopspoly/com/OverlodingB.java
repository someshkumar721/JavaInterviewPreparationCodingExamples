package Oopspoly.com;

public class OverlodingB extends OverLodingA {
	
	public void test3()
	{
		System.out.println("test3 call");
	}
	public int show(int a, int b)
	{
		System.out.println("adding show--"+(a+b));
		
		return a+b;
	}

}
