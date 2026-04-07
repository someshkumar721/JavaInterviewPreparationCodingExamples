package UsingEmbadedAndEmbadable;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Products {
	
	@Id
	@GeneratedValue
	private int pid;
	private String pname;
	private String ptype;
	@Embedded
	private productPrice pp;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getPtype() {
		return ptype;
	}
	public void setPtype(String ptype) {
		this.ptype = ptype;
	}
	public productPrice getPp() {
		return pp;
	}
	public void setPp(productPrice pp) {
		this.pp = pp;
	}
	
	

}
