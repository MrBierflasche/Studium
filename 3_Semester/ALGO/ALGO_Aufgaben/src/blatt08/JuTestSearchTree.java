package blatt08;

/** JUnit test cases for class SearchTree
 * 
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Random;

public class JuTestSearchTree {
	// all three arrays contain the same set of values from -4 to 5:
	public final static int[] values1 = { -4, -3, -2, -1, 0, 1, 2, 3, 4, 5 };
	public final static int[] values2 = { 5, -1, -3, 1, -2, 0, 4, -4, 2, 3 };
	public final static int[] values3 = { 0, 1, 2, 3, 4, 5, -1, -2, -3, -4 };


	/** tests for sumLeaves() and countInternNodes() methods */
	@Test
	public void testSumLeaves1() {
		SearchTree t1 = new SearchTree();

		// empty tree has 0 internal nodes and 0 leaves
		assertEquals(0, t1.sumLeaves());

		t1.insert(1);
		// tree consisting of one node has 1 leaf and 0 internal nodes
		assertEquals(1.0, t1.sumLeaves());

		// build tree that is degenerated to a linear list
		for (int n = 2; n <= 10; n++) {
			t1.insert(n);
		}
		// degenerated tree has just one leaf with value 10 and 9 internal nodes
		assertEquals(10, t1.sumLeaves());
	}

	/** another test for testSumLeaves()  */
	@Test
	public void testSumLeaves2() {
		// build complete tree of height 3, 3 internal nodes and 4 leaves)
		//   5
		//  / \
		//  3  7
		// / \ / \
		// 2 4 6 8
		SearchTree t2 = new SearchTree();
		t2.insert(5);
		t2.insert(3);
		t2.insert(7);

		t2.insert(2);
		t2.insert(4);
		t2.insert(6);
		t2.insert(8);

		assertEquals(20, t2.sumLeaves());
	}

	/** more tests for countLeaves() and countInternals() methods */
	@Test
	public void testCountNodes3() {
		// build tree with 2 leaves and 3 internal nodes:
		//
		//    5
		//   / \
		//  3   7
		//  /  /
		// 2  6
		//
		SearchTree t3 = new SearchTree();
		t3.insert(5);
		t3.insert(3);
		t3.insert(7);
		t3.insert(2);
		t3.insert(6);
		assertEquals(8, t3.sumLeaves());
	}
	
	/** more tests for countLeaves() and countInternals() methods */
	@Test
	public void testCountNodes4() {
		// build tree with 2 leaves and 3 internal nodes:
		//
		//    5
		//   / \
		//  3   9
		//     /
		//    6
		//     \
		//      8
		SearchTree t3 = new SearchTree();
		t3.insert(5);
		t3.insert(3);
		t3.insert(9);
		t3.insert(6);
		t3.insert(8);
		assertEquals(11, t3.sumLeaves());
	}


	/** test method for asListSorted() */
	@Test
	public void testasListSorted_1() {

		SearchTree tree = new SearchTree();
		ArrayList<Integer> list;

		// empty tree gives empty list
		list = tree.toSortedList();
		assertEquals(0, list.size());

		// insert 10 different values from -4 to 5
		for (int n : values3) {
			tree.insert(n);
		}

		// result should be a sorted list of length 10
		list = tree.toSortedList();
		assertEquals(10, list.size());

		// check if list is sorted in ascending order
		for (int i = 0; i < 10; i++) {
			int wert = list.get(i);
			assertEquals(i - 4, wert);
		}
	}
	
	
	
	/** Another test method asListSorted() */
	@Test
	public void testasListSorted_2() {
		// build tree with values 2,3,5,6,7:
		//
		//    5
		//   / \
		//  3   7
		//  /  /
		// 2  6
		//
		SearchTree t2 = new SearchTree();
		t2.insert(5);
		t2.insert(3);
		t2.insert(7);
		t2.insert(2);
		t2.insert(6);

		ArrayList<Integer> list = t2.toSortedList();
		assertEquals(2, list.get(0));
		assertEquals(3, list.get(1));
		assertEquals(5, list.get(2));
		assertEquals(6, list.get(3));
		assertEquals(7, list.get(4));
	}
	

	/** tests deleteMinimum() method
	 *  Build three different trees each with values from -4 to 5
	 *  and then deletes all of the values */
	@Test
	public void testDeleteMinimum_1() {
		// Build tree with integer values from -4 to 5.
		SearchTree tree1 = new SearchTree();
		for (int n : values1) {
			tree1.insert(n);
		}

		// build another tree with values form -4 to 5
		SearchTree tree2 = new SearchTree();
		for (int n : values2) {
			tree2.insert(n);
		}

		// build third tree with values from -4 to 5
		SearchTree tree3 = new SearchTree();
		for (int n : values3) {
			tree3.insert(n);
		}

		// remove all values with deleteMin(). Values expected from -4 to 5
		for (int expected = -4; expected <= 5; expected++) {
			assertEquals(expected, tree1.deleteMinimum());
			assertEquals(expected, tree2.deleteMinimum());
			assertEquals(expected, tree3.deleteMinimum());
		}

		// not the trees whould be empty
		assertTrue(tree1.isEmpty());
		assertTrue(tree2.isEmpty());
		assertTrue(tree3.isEmpty());
	}

	/** tests deleteMinimum() method */
	@Test
	public void testDeleteMinimum_2() {
		// Build tree with 10 values from -4 to 5
		SearchTree tree = new SearchTree();
		for (int n : values1) {
			tree.insert(n);
		}

		// delete 5 minimum values
		assertEquals(-4, tree.deleteMinimum());
		assertEquals(-3, tree.deleteMinimum());
		assertEquals(-2, tree.deleteMinimum());
		assertEquals(-1, tree.deleteMinimum());
		assertEquals(0, tree.deleteMinimum());

		// reenter values from -4 to -0
		tree.insert(-2);
		tree.insert(0);
		tree.insert(-3);
		tree.insert(-4);
		tree.insert(-1);

		// delete all entries
		for (int n = -4; n <= 5; n++) {
			assertEquals(n, tree.deleteMinimum());
		}

		assertTrue(tree.isEmpty());
	}
	
	/** test deleteMinimum() method with randomly generated tree 
	 * consisting of 100 nodes */
	@Test
	public void testDeleteMinimum_3() {
		Random rand = new Random();
		// build search tree with 100 values
		SearchTree rtree = new SearchTree();
		for (int i = 0 ; i < 100; i++) {
			int v = rand.nextInt();
			rtree.insert(v);
		}
		
		int valuePrevious = rtree.deleteMinimum();
		
		// deleteMin() must provide as strongly increasing sequence of values
		while (!rtree.isEmpty()) {
			int valueCurrent = rtree.deleteMinimum();
			assertTrue(valuePrevious < valueCurrent);
			valuePrevious = valueCurrent;
		}
	}

	/**
	 * check deleteMinimum() for empty tree.
	 * IllegalStateException expected
	 */
	@Test
	public void testDeleteMinimum_empty() {
		SearchTree tree = new SearchTree();
		assertThrows(IllegalStateException.class, () -> {
			tree.deleteMinimum();
		});
	}

	/** test equals() method for search trees */
	@Test
	public void testSameValues_1() {
		// Build two different trees with same value set
		SearchTree tree1 = new SearchTree();
		for (int n : values1) {
			tree1.insert(n);
		}

		SearchTree tree2 = new SearchTree();
		for (int n : values2) {
			tree2.insert(n);
		}

		SearchTree tree3 = new SearchTree();
		for (int n : values3) {
			tree3.insert(n);
		}

		assertTrue(tree1.sameValues(tree2));
		assertTrue(tree2.sameValues(tree1));

		assertTrue(tree1.sameValues(tree3));
		assertTrue(tree3.sameValues(tree1));

		assertTrue(tree2.sameValues(tree3));
		assertTrue(tree3.sameValues(tree2));

	}

	/** test sameValues method for search trees */
	@Test
	public void testSameValues_2() {
		// Build first tree with values -4 to 5
		SearchTree tree1 = new SearchTree();
		for (int n : values1) {
			tree1.insert(n);
		}

		// Build another tree with values -4 to 5
		SearchTree tree2 = new SearchTree();
		for (int n : values2) {
			tree2.insert(n);
		}

		assertTrue(tree1.sameValues(tree2));

		// add one more value to tree1
		tree1.insert(8);

		// now trees no longer contain the same set of values
		assertFalse(tree1.sameValues(tree2));
	}

	@Test
	public void testSameValues_3() {
		// Build first tree with values -4 to 5
		SearchTree tree1 = new SearchTree();
		for (int n : values1) {
			tree1.insert(n);
		}

		// Build second tree with values -4 to 5
		SearchTree tree2 = new SearchTree();
		for (int n : values2) {
			tree2.insert(n);
		}

		assertTrue(tree1.sameValues(tree2));

		// add one more value to tree2
		tree2.insert(42);

		// now trees no longer contain the same set of values
		assertFalse(tree1.sameValues(tree2));
	}
	
	


}
