//Jack Boyle

package ie.atu.flight;

public interface Payable {
	public final double pay = 10000;
	
	public abstract double calculatePay(double taxPercentage);
	double incrementSalary(double incrementAmount);
}
