//Jack Boyle

package ie.atu.flight;

import java.io.Serializable;

public class Name implements Serializable {
	
	private String t;
	private String fN;
	private String sN;
	
	public Name() {
		this.t = null;
		this.fN = null;
		this.sN = null;
	}
	
	public Name(String t, String fN, String sN) {
		this.t = t;
		this.fN = fN;
		this.sN = sN;
	}
	
	//Methods
	public String toString() {
		return t + ". " + fN + " " + sN;
	}
	
	public boolean equals(Object obj) {
		if (this.toString().equals(obj.toString())) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void setTitle(String t) {
		this.t = t;
	}
	public String getTitle() {
		return t;
	}
	
	public void setForename(String fN) {
		this.fN = fN;
	}
	public String getForename() {
		return fN;
	}
	
	public void setSurname(String sN) {
		this.sN = sN;
	}
	public String getSurname() {
		return sN;
	}
	
	public boolean isFemale() {
		if(t.contains("Ms") || t.contains("Miss") || t.contains("Mrs")) {
			return true;
		}
		else {
			return false;
		}
	}
}
