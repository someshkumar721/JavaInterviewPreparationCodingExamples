package Suprefsub.com;

public class Subject extends Student {

	private int sbid;
	private String sbname;
	private double sbfee;
	
	public Subject(int sid, String sname, int sage) {
		super(sid, sname, sage);
		
	}

	public Subject(int sid, String sname, int sage, int sbid, String sbname, double sbfee) {
		super(sid, sname, sage);
		this.sbid = sbid;
		this.sbname = sbname;
		this.sbfee = sbfee;
	}

	
}
