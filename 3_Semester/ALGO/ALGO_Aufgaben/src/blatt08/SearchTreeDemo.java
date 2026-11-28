package blatt08;

import java.util.Arrays;

public class SearchTreeDemo {

	public static void main(String[] args) {
		demo1();
		System.out.println();

		demo2();
		System.out.println();

		sortDemo();
	}

	public final static int[] data1 = { 4, 2, 12, 1, 7, 11, 5, 8, 15, 9, 13, 14, 3, 10, 6, };

	/** build tree containing 15 values */
	public static void demo1() {
		System.out.println("Demo1 1:");

		SearchTree tree1 = new SearchTree();

		for (int n : data1) {
			tree1.insert(n);
		}

		tree1.print();

		System.out.println("- height: " + tree1.height());
		System.out.println("- sum of leave nodes: " + tree1.sumLeaves());
		System.out.print("- all values sorted: ");
		for (int n : tree1.toSortedList()) {
			System.out.print(n + ", ");
		}
		System.out.println();

	}

	/** Builds a search tree containing 100 randomly chosen values */
	public static void demo2() {
		System.out.println("Demo 2:");

		SearchTree tree2 = new SearchTree();
		// insert n random values (from -500 to 499) into the tree
		for (int i = 0; i < 100; i++) {
			int v = (int) (Math.random() * 1000 - 500);
			tree2.insert(v);
		}

		tree2.print();

		System.out.println("- height: " + tree2.height());
		System.out.println("- all values sorted: ");
		for (double v : tree2.toSortedList()) {
			System.out.println("\t" + v);
		}
		System.out.println();

		// remove minimum value
		double min = tree2.deleteMinimum();
		System.out.println("- deleteMinimum: " + min);
		System.out.println();
		tree2.print();

	}

	public static void sortDemo() {
		System.out.println("unsorted: " + Arrays.toString(data1));
		searchTreeSort(data1);
		System.out.println("sorted: " + Arrays.toString(data1));
	}

	/**
	 * sort contents of array data. It is assumed that all entries are distinct from
	 * each other
	 */
	public static void searchTreeSort(int[] data) {
		SearchTree tree = new SearchTree();
		for (int x : data) {
			tree.insert(x);
		}
		for (int index = 0; index < data.length; index++) {
			data[index] = tree.deleteMinimum();
		}
	}
}
