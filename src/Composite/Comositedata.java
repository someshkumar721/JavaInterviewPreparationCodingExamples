package Composite;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Comositedata {
	
	
	private String pname;
	private int page;
	private String pqual;
	
	@EmbeddedId
	private CompositeAdd cadd;
	
	public CompositeAdd getCadd() {
		return cadd;
	}
	public void setCadd(CompositeAdd cadd) {
		this.cadd = cadd;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public String getPqual() {
		return pqual;
	}
	public void setPqual(String pqual) {
		this.pqual = pqual;
	}
	
	
	

}
