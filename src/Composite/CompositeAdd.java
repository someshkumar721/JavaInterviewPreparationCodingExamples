package Composite;

import java.io.Serializable;

import javax.persistence.Embeddable;

@Embeddable
public class CompositeAdd implements Serializable {

	private String phadd;
	private String padd;
	public String getPhadd() {
		return phadd;
	}
	public void setPhadd(String phadd) {
		this.phadd = phadd;
	}
	public String getPadd() {
		return padd;
	}
	public void setPadd(String padd) {
		this.padd = padd;
	}
}
