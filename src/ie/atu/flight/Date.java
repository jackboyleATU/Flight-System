//Jack Boyle
package ie.atu.flight;

public class Date {
	private int day, month, year;
	
	public Date() {
		day = 0;
		month = 0;
		year = 0;
	}
	
	public Date(int d, int m, int y) {
		day = d;
		month = m;
		year = y;
	}
	
	
	//methods
	public String toString() {
		return day + "/" + month + "/" + year;
	}
	
	public boolean equals(Object obj) {
		if (this.toString().equals(obj.toString())) {
			return true;
		}
		else {
			return false;
		}
	}
	
	
	public int getDay() {
		return day;
	}
	
	public int getMonth() {
		return month;
	}

	public int getYear() {
		return year;
	}
	
	public void setDay(int setDayTo) throws IllegalArgumentException{
	      if(setDayTo < 1 || setDayTo > 31)
	         throw new IllegalArgumentException("Invalid day.");
		   
	      // NO EXCEPTION THROWN
	      day=setDayTo;
	   }
	   public void setMonth(int setMonthTo)throws IllegalArgumentException{
	      if(setMonthTo < 1 || setMonthTo > 12)
	         throw new IllegalArgumentException("Invalid month.");		

	      // NO EXCEPTION THROWN
	      month = setMonthTo;
	   }
	   public void setYear(int setYearTo)throws IllegalArgumentException{
	      if(setYearTo <1900)
	         throw new IllegalArgumentException("Invalid year.");		

	      // NO EXCEPTION THROWN
	      year = setYearTo;
	   }
}
