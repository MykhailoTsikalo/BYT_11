package ex4;

public class Person {
	public String last;
	public String first;
	public String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	// fixes "Feature envy" and "Duplicated code" by centralizing "First [Middle] Last" formatting on Person
	public String formatFirstMiddleLast() {
		if (middle != null) {
			return first + " " + middle + " " + last;
		}
		return first + " " + last;
	}

	// fixes "Feature envy" and "Duplicated code" by centralizing "Last, First [Middle]" formatting on Person
	public String formatLastFirstMiddle() {
		String base = last + ", " + first;
		if (middle != null) {
			return base + " " + middle;
		}
		return base;
	}
}