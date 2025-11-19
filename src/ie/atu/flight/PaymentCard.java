//Jack Boyle

package ie.atu.flight;

public class PaymentCard {
	long number;
	Date expiryDate;
	int securityCode;
	
	public PaymentCard(long number, Date expiry, int securityCode) {
		this.number = number;
		this.expiryDate = expiry;
		this.securityCode = securityCode;
	}
	
	public String toString() {
		return "Card Number: " +this.number;
	}
	
	public boolean equals(Object o) {
		PaymentCard cardObj;
		if(o instanceof PaymentCard) {
			cardObj = (PaymentCard)o;
		}
		else
			return false;
		
		return 	this.number == cardObj.number &&
				this.expiryDate == cardObj.expiryDate &&
				this.securityCode == cardObj.securityCode;
	}
	
	public long getNumber() {return number;}
	
	public Date getExpiryDate() {return expiryDate;}
	
	public int getSecurityCode() {return securityCode;}
}
