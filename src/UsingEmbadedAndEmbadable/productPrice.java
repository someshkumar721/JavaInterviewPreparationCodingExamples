package UsingEmbadedAndEmbadable;

import javax.persistence.Embeddable;

@Embeddable
public class productPrice {

	private int pexp;
	private String pqun;
	public int getPexp() {
		return pexp;
	}
	public void setPexp(int pexp) {
		this.pexp = pexp;
	}
	public String getPqun() {
		return pqun;
	}
	public void setPqun(String pqun) {
		this.pqun = pqun;
	}
	
	
}

