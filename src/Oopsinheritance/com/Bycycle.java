package Oopsinheritance.com;

public class Bycycle {

	
	public int gear;
	public int speed;
	
	public Bycycle(int gear, int speed) {
		super();
		this.gear = gear;
		this.speed = speed;
	}
	public void applyBreak(int decrement) {
		
		speed = decrement;
	}
   public void SpeedUp(int increment) {
		
		speed = increment;
	}
@Override
   public String toString() {
	return "gear=" + gear + ", speed=" + speed;
   }
   
   
}
