package ex4;

public class Client2 {

	// Removes "Feature envy" and "Duplicated code" by reusing Person's formatting method
	public static String formatPerson(Person person) {
		return person.formatLastFirstMiddle();
	}

}