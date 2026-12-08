
package stats;

import java.util.Arrays;

/**
 * A class for calculating statistics from a collection of integer values.
 *
 * @author YourName
 */
public class Stats {

	// Encapsulated attributes
	private int[] numbers;
	private int count;

	/**
	 * Constructs a Stats object with the specified capacity.
	 *
	 * @param capacity maximum number of values that can be stored
	 */
	public Stats(int capacity) {
		numbers = new int[capacity];
	}

	/**
	 * Adds an integer value to the collection.
	 *
	 * @param value the integer value to add
	 */
	public void addValue(int value) {
		numbers[count] = value;
		count++;
	}

	/**
	 * Returns the number of values actually added.
	 *
	 * @return the current count of added values
	 */
	public int getCount() {
		return this.count;
	}

	/**
	 * Finds the maximum value in the collection.
	 *
	 * @return the highest added value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMax() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added"
			);
		}

		int max = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
			}
		}

		return max;
	}

	/**
	 * Finds the minimum value in the collection.
	 *
	 * @return the lowest added value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMin() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added"
			);
		}

		int min = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] < min) {
				min = numbers[i];
			}
		}

		return min;
	}

	/**
	 * Calculates the sum of all added values.
	 *
	 * @return the total of all added values
	 */
	public int getTotal() {
		int total = 0;

		for (int i = 0; i < count; i++) {
			total += numbers[i];
		}

		return total;
	}

	/**
	 * Calculates the average of all added values.
	 *
	 * @return the average as a double
	 * @throws IllegalStateException if no values have been added
	 */
	public double getAverage() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added"
			);
		}

		int total = getTotal();

		return total / (double) count;
	}

	@Override
	public String toString() {
		return Arrays.toString(numbers);
	}
}
