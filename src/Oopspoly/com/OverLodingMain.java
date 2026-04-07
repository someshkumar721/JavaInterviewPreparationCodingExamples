package Oopspoly.com;

public class OverLodingMain {

	public static void main(String[] args) {
		
		OverLodingA a = new OverLodingA();
		a.test();
		a.add(10, 12);
		a.div(36, 10);
		a.test1("Somesh");
		
		OverlodingB b = new OverlodingB();
		b.test();
		b.show(10, 10);
		b.add(20, 10);
		
		System.out.println("--------------------");
		
		OverLodingA ab = new OverlodingB();
		ab.test();
		ab.test1("Sadvi");
		ab.add(20, 20);
		ab.div(20, 10);
		
		
	}

}
