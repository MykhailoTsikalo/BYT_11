package ex4;

import java.io.*;

public class Client1 {

	// Removes "Feature envy" by delegating name formatting to Person instead of accessing fields directly
	public static void printPerson(Writer out, Person person) throws IOException {
		out.write(person.formatFirstMiddleLast());
	}

}