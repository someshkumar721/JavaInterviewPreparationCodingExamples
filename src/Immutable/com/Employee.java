package Immutable.com;

public final class Employee {

	final String pancardNumber;
	
	/*
	 * public Employee(String pancardNumber) { this.pancardNumber=pancardNumber; }
	 */  
	public String getPancardNumber(){    
	return pancardNumber;    
	}
	public Employee(String pancardNumber) {
		super();
		this.pancardNumber = pancardNumber;
	}    
	}    
	

