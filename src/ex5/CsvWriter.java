package ex5;

public class CsvWriter {
	public CsvWriter() {
	}

	public void write(String[][] lines) {
		for (int i = 0; i < lines.length; i++) {
			writeLine(lines[i]);
		}
	}

	private void writeLine(String[] fields) {
		if (fields.length == 0) {
			System.out.println();
			return;
		}

		writeField(fields[0]);
		for (int i = 1; i < fields.length; i++) {
			System.out.print(",");
			writeField(fields[i]);
		}
		System.out.println();
	}

	// fixed "Duplicated code" by formatting the field into a single string before writing to output
	private void writeField(String field) {
		System.out.print(formatField(field));
	}

	// fixed "Duplicated code" by handling quoting and quote-doubling logic in one place
	private String formatField(String field) {
		if (!needsQuoting(field)) {
			return field;
		}

		StringBuilder quoted = new StringBuilder();
		quoted.append('\"');
		for (int i = 0; i < field.length(); i++) {
			char c = field.charAt(i);
			if (c == '\"') {
				quoted.append("\"\"");
			} else {
				quoted.append(c);
			}
		}
		quoted.append('\"');
		return quoted.toString();
	}

	private boolean needsQuoting(String field) {
		return field.indexOf(',') != -1 || field.indexOf('\"') != -1;
	}
}