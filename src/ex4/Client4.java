package ex4;

public class Client4 {

	// Removes "Feature envy" and "Duplicated code" by reusing Person's formatting method
	public static String toString(Person person) {
		return person.formatLastFirstMiddle();
	}

}