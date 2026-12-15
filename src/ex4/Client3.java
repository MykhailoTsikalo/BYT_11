package ex4;

import java.io.*;

public class Client3 {

	// Removes "Feature envy" and "Duplicated code" by reusing Person's formatting method
	public static void display(Writer out, Person person) throws IOException {
		out.write(person.formatLastFirstMiddle());
	}

}