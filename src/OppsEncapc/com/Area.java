package OppsEncapc.com;

public class Area {
	
	int length;
	int breadth;
	
	Area(int length, int breadth){
		
		this.length = length;
		this.breadth = breadth;
	}
   public void getArea() {
	   
	   int area = length * breadth;
	   System.out.println("Area--"+area);
   }
	public static void main(String[] args) {
		
		
		Area a = new Area(10, 12);
		a.getArea();
	}

}
