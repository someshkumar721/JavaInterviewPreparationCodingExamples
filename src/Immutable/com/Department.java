package Immutable.com;

public class Department {

	
	String dname;
	public Department dp;
	

	public Department(String dname) {
		super();
		this.dname = dname;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	@Override
	public String toString() {
		return "dname=" + dname;
	}
}
