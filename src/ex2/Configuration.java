package ex2;

import java.util.Objects;
import java.util.Properties;

public class Configuration {
	public int interval;
	public int duration;
	public int departure;

	public void load(Properties props) throws ConfigurationException {
		// Fail early with a clear message if a null Properties instance is passed
		Objects.requireNonNull(props, "props must not be null");

		// parse and validate each property using shared helpers to avoid repeating lookup and range checks
		int parsedInterval = parsePositiveInt(props, "interval", "monitor interval", "monitor interval > 0");
		int parsedDuration = parseMultipleOfInterval(
				props, "duration", "duration", "duration > 0", "duration % interval", parsedInterval);
		int parsedDeparture = parseMultipleOfInterval(
				props, "departure", "departure offset", "departure > 0", "departure % interval", parsedInterval);

		// comit validated values together so a failed property leaves existing state untouched
		this.interval = parsedInterval;
		this.duration = parsedDuration;
		this.departure = parsedDeparture;
	}

	// Centralizes missing-key, integer-parsing, and positivity checks for all configuration properties
	private int parsePositiveInt(Properties props, String key, String missingMessage, String nonPositiveMessage)
			throws ConfigurationException {
		String rawValue = props.getProperty(key);
		if (rawValue == null) {
			throw new ConfigurationException(missingMessage);
		}

		final int value;
		try {
			// trim surrounding whitespace before parsing and wrap parse errors with context and cause
			value = Integer.parseInt(rawValue.trim());
		} catch (NumberFormatException e) {
			throw new ConfigurationException("Invalid integer for " + key + ": " + rawValue, e);
		}

		if (value <= 0) {
			throw new ConfigurationException(nonPositiveMessage);
		}
		return value;
	}

	// Reuses positive-int parsing and adds the divisibility check against interval in one place
	private int parseMultipleOfInterval(
			Properties props,
			String key,
			String missingMessage,
			String nonPositiveMessage,
			String moduloMessage,
			int intervalValue) throws ConfigurationException {
		int value = parsePositiveInt(props, key, missingMessage, nonPositiveMessage);
		if (value % intervalValue != 0) {
			throw new ConfigurationException(moduloMessage);
		}
		return value;
	}
}