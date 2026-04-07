package Oopsinheritance.com;

public class MountBike extends Bycycle {
	
	public int seatHeight;

	
	
	public MountBike(int gear, int speed, int seatHeight) {
		super(gear, speed);
		this.seatHeight = seatHeight;
	}

  public void setHeight(int newValue) {
	  
	  seatHeight = newValue;
  }

@Override
public String toString() {
	return "MountBike [seatHeight=" + seatHeight + "]";
}

	

}
