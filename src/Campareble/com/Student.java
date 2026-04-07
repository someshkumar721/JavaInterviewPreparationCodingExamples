package Campareble.com;

import java.util.Objects;

public class Student implements Comparable<Student> {
	
	
	private int sid;
	private String sname;
	private int sage;
	private String squal;
	
	@Override
	public String toString() {
		return "sid=" + sid + ", sname=" + sname + ", sage=" + sage + ", squal=" + squal;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(sage, sid, sname, squal);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return sage == other.sage && sid == other.sid && Objects.equals(sname, other.sname)
				&& Objects.equals(squal, other.squal);
	}
	public Student() {}
	public Student(int sid, String sname, int sage, String squal) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.sage = sage;
		this.squal = squal;
		
		
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getSage() {
		return sage;
	}
	public void setSage(int sage) {
		this.sage = sage;
	}
	public String getSqual() {
		return squal;
	}
	public void setSqual(String squal) {
		this.squal = squal;
	}
	@Override
	public int compareTo(Student o) {
		
		return sname.compareTo(o.getSname());
	}
	
	

}
