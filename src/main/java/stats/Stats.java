
package stats;

import java.util.Arrays;

/**
 * Calculates statistical metrics from a dynamic collection of integer values.
 *
 * @author Rohit Shrestha
 */
public class Stats {

	// Encapsulated attributes
	private int[] numbers;
	private int count;

	/**
	 * Constructs a Stats object with a specified maximum capacity.
	 *
	 * @param capacity the maximum number of integers that can be stored
	 */
	public Stats(int capacity) {
		numbers = new int[capacity];
	}

	/**
	 * Adds an integer value to the collection.
	 *
	 * @param value the integer value being appended
	 */
	public void addValue(int value) {
		numbers[count] = value;
		count++;
	}

	/**
	 * Returns the number of values currently stored.
	 *
	 * @return the number of added values
	 */
	public int getCount() {
		return this.count;
	}

	/**
	 * Calculates the maximum value in the collection.
	 *
	 * @return the maximum integer value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMax() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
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
	 * Calculates the minimum value in the collection.
	 *
	 * @return the minimum integer value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMin() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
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
	 * @return the total sum of the stored integers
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
	 * @return the average as a double value
	 * @throws IllegalStateException if no values have been added
	 */
	public double getAverage() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
			);
		}

		return getTotal() / (double) count;
	}

	/**
	 * Returns the stored array as a string.
	 *
	 * @return a string representation of the numbers array
	 */
	@Override
	public String toString() {
		return Arrays.toString(numbers);
	}
}
