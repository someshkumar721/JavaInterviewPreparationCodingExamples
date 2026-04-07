package Personinfo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.SecondaryTable;

@Entity
@SecondaryTable(name="CurrentAdd")
public class Adddata {
     
	@Override
	public String toString() {
		return "Adddata [aid=" + aid + ", phadd=" + phadd + ", phloc=" + phloc + ", cadd=" + cadd + ", cloc=" + cloc
				+ "]";
	}
	@Id
	@GeneratedValue
	private int aid;
	private String phadd;
	private String phloc;
	
	@Column(table = "CurrentAdd")
	private String cadd;
	@Column(table = "CurrentAdd")
	private String cloc;
	
	public int getAid() {
		return aid;
	}
	public void setAid(int aid) {
		this.aid = aid;
	}
	public String getPhadd() {
		return phadd;
	}
	public void setPhadd(String phadd) {
		this.phadd = phadd;
	}
	public String getPhloc() {
		return phloc;
	}
	public void setPhloc(String phloc) {
		this.phloc = phloc;
	}
	public String getCadd() {
		return cadd;
	}
	public void setCadd(String cadd) {
		this.cadd = cadd;
	}
	public String getCloc() {
		return cloc;
	}
	public void setCloc(String cloc) {
		this.cloc = cloc;
	}
	
	
	
	
}
