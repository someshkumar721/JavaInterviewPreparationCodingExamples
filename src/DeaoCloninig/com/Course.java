package DeaoCloninig.com;

public class Course implements Cloneable {

	
	private int cid;
	private String cname;
	private String cdou;
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getCdou() {
		return cdou;
	}
	public void setCdou(String cdou) {
		this.cdou = cdou;
	}
	
	 public Object clone() throws CloneNotSupportedException
	  {
		return super.clone();
		  
	  }
}
