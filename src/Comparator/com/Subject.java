package Comparator.com;

import java.util.Comparator;

public class Subject implements Comparator<Subject>{

	private int sbid;
	private String sbname;
	private int sbfee;
	
	public Subject() {}
	public Subject(int sbid, String sbname, int sbfee) {
		super();
		this.sbid = sbid;
		this.sbname = sbname;
		this.sbfee = sbfee;
	}
	@Override
	public String toString() {
		return "sbid=" + sbid + ", sbname=" + sbname + ", sbfee=" + sbfee;
	}
	public int getSbid() {
		return sbid;
	}
	public void setSbid(int sbid) {
		this.sbid = sbid;
	}
	public String getSbname() {
		return sbname;
	}
	public void setSbname(String sbname) {
		this.sbname = sbname;
	}
	public int getSbfee() {
		return sbfee;
	}
	public void setSbfee(int sbfee) {
		this.sbfee = sbfee;
	}
	@Override
	public int compare(Subject o1, Subject o2) {
		
		return 0;
	}
	
	
}
