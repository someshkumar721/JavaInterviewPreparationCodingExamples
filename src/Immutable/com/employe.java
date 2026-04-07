package Immutable.com;

public final class employe {

	private final int eid;
	private final String ename;
	private final double esal;
	private final Department dp;
	
	public employe(int eid, String ename, double esal, Department dp) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		
		dp= new Department(dp.dname);
		this.dp = dp;
	}

	@Override
	public String toString() {
		return "eid=" + eid + ", ename=" + ename + ", esal=" + esal + ", dp=" + dp;
	}

	public Department getDp() {
		return dp;
	}

	public int getEid() {
		return eid;
	}

	public String getEname() {
		return ename;
	}

	public double getEsal() {
		return esal;
	}

}
