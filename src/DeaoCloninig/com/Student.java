package DeaoCloninig.com;


public class Student implements Cloneable {

	
	private int sid;
	private String sname;
	private int sage;
	private Course cou;
	public Course getCou() {
		return cou;
	}
	public void setCou(Course cou) {
		this.cou = cou;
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
	
	public Object clone() throws CloneNotSupportedException
	{
		Student z = (Student) super.clone();
		
		z.cou = (Course) cou.clone();
		return z;
		
		
	}
}
