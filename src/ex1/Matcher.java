package ex1;

public class Matcher {
	public Matcher() {
	}

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		//Check it first to avoid unnecessary calculations
		if (actual.length != expected.length)
			return false;


		//do all calculations in one loop instead of two
		for (int i = 0; i < actual.length; i++) {
			if (actual[i] > clipLimit)
				actual[i] = clipLimit;
			if (Math.abs(expected[i] - actual[i]) > delta)
				return false;
		}


		return true;
	}
}