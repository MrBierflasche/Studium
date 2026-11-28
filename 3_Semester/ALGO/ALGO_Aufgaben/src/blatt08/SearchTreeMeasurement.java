package blatt08;

import java.util.Random;


/**
 * Runtime measurements for some search tree operations
 */
public class SearchTreeMeasurement {
	public static final int MIN_N = 10;
	public static final int MAX_N = 1000000;

	public static void main(String[] args) {
		System.out.println("Runtime measurement sameValues():");

		for (int n = MIN_N; n <= MAX_N; n *= 10) {
			runtimeEquals(n);
		}

		System.out.println("\n- done -");

	}
	
	/** measure runtime of operation t1.sameValues(t2) for two trees build from random data of size n */
	public static void runtimeEquals(int n) {
		SearchTree t1 = new SearchTree();
		SearchTree t2 = new SearchTree();

		// compute n random values
		Random rand = new Random();
		int[] values = new int[n];
		for (int i = 0; i < values.length; i++) {
			values[i] = rand.nextInt();
		}

		// insert values into the first tree t1
		for (int i = 0; i < values.length; i++) {
			int v = values[i];
			t1.insert(v);
		}

		// insert same values in reverse order into second tree t2.
		// so t2 contains the same values as t1, but has another
		// tree structure
		for (int i = values.length - 1; i >= 0; i--) {
			int v = values[i];
			t2.insert(v);
		}

		System.out.printf("n = %8d:", n);

		long start1 = System.nanoTime();
		boolean result1 = t1.sameValues(t2);
		double runtimeMS = (System.nanoTime() - start1) / 1.0e6;
		
		System.out.printf(" runtime %8.2f ms, ", runtimeMS);
		System.out.printf(" t1.sameValues(t2) = %b, ", result1);
		System.out.printf(" t1.height() = %3d, ", t1.height());
		System.out.printf(" t2.height() = %3d %n",  t2.height());

	}

}
