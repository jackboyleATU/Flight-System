//Jack Boyle

package ie.atu.testers;

import ie.atu.flight.Aircraft;
import java.util.ArrayList;

public class AircraftTester {

	public static void main(String[] args) {
		
		ArrayList<Aircraft> ourFleet = new ArrayList<Aircraft>();
		
		for (int i = 0; i < 5; i++) {
			ourFleet.add(new Aircraft("Boeing 737", 152, 26000));
		}
		for (int i = 0; i < 3; i++) {
			ourFleet.add(new Aircraft("Airbus A03", 180, 60000));
		}
		
		System.out.println("=== Aircraft Available ===");
		for (Aircraft a : ourFleet) {
			System.out.println(a);
		}
		System.out.println();
		
		System.out.println("=== BOEING 737 LIST ===");
		int boeingCount = 0;
		for (Aircraft a : ourFleet) {
			if(a.getModel().contains("Boeing 737")) {
				boeingCount++;
				System.out.println(a);
			}
		}
		System.out.println(boeingCount + "BOEING 737(S)");
		System.out.println();
		
		for (Aircraft a : ourFleet) {
			a.refuel(10000);
		}
		
		System.out.println("=== After Refueling Aircraft ===");
		for (Aircraft a : ourFleet) {
			System.out.println(a.getRegNumber() + " " + a.getModel()+ " " + a.getFuelLevel() + " litres.");
		}

	}

}
