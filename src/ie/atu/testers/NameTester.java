//Jack Boyle

package ie.atu.testers;

import ie.atu.flight.Name;

public class NameTester {

	public static void main(String[] args) {
		
		Name name = new Name("Ms", "Jane", "Doe");

		System.out.println(name.toString());
		System.out.println(name.getForename());
		System.out.println(name.getSurname());
		System.out.println(name.isFemale());
		System.out.println();
		
		Name name2 = new Name("Mr", "John", "Doe");
		
		System.out.println(name2.toString());
		System.out.println(name2.getForename());
		System.out.println(name2.getSurname());
		System.out.println(name2.isFemale());
		System.out.println();
		
		System.out.println(name.equals(name2));
		name2.setTitle("Ms");
		name2.setForename("Jane");
		System.out.println(name.equals(name2));
	}

}
