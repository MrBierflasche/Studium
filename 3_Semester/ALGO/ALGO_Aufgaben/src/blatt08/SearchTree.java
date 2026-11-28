package blatt08;

import java.util.*;

/**
 * Implementation of binary search trees with int values as payload
 * 
 */
public class SearchTree {

	/** node of a search tree */
	private class TreeNode {
		public TreeNode left;
		public TreeNode right;
		public int value;

		/** initializes a leaf node with given value */
		public TreeNode(int value) {
			this.value = value;
			left = null;
			right = null;
		}
	}

	private TreeNode root = null;
	
	//////////////////////////////////////////////////////////////////////////
	// Aufgabe 8.1
	//////////////////////////////////////////////////////////////////////////

	public int sumLeaves() {
        if (root == null) {
            return 0;
        }

        int sum = 0;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        // Durchlauft alle Knoten des Baums der Reihe nach
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            // Links und rechts leer, also Blatt
            if (node.left == null && node.right == null) {
                sum += node.value;
            }
            else {
                // fügt links hinzu, wenn es ihn gibt
                if (node.left != null) {
                    queue.add(node.left);
                }

                // fügt rechts hinzu, wenn es ihn gibt
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
        }

        return sum;
	}

	/** removes the minimum value from the tree and returns it */
	public int deleteMinimum() {
        if (root == null) {
            throw new IllegalStateException();
        }

        // Wenn die Wurzel kein linkes Kind hat ==> Root == Minimum
        if (root.left == null) {
            int min = root.value;
            root = root.right; // rechtes Kind neue Wurzel
            return min;
        }

        // Im Suchbaum Minimum ganz links
        TreeNode current = root;
        while (current.left.left != null) {
            current = current.left;
        }

        int min = current.left.value;

        // Entfernt den kleinsten Knoten => sein rechtes Kind rückt an diese Stelle
        current.left = current.left.right;

        return min;
	}

	/**
	 * Returns sorted list of all values stored in the tree
	 */
	public ArrayList<Integer> toSortedList() {
        ArrayList<Integer> result = new ArrayList<>();
        toSortedList(root, result);
        return result;
	}

    private void toSortedList(TreeNode node, ArrayList<Integer> list) {
        if (node == null) {
            return;
        }

        // Zum Sortieren Inorder-Traversierung (Links – Wurzel – Rechts) verwenden
        toSortedList(node.left, list);
        list.add(node.value);
        toSortedList(node.right, list);
    }

	/** Checks if both trees contain the same set of values */
	public boolean sameValues(SearchTree other) {
        if (other == null) {
            return false;
        }

        // Durch die Traversierung müsste die gleiche Liste bei Gleichheit entstehen, obwohl sie unterschiedlich aufgebaut sind
        return this.toSortedList().equals(other.toSortedList());
	}
	
	
    //////////////////////////////////////////////////////////////////////////

	/**
	 * Insert value v into the tree (recursively)
	 */
	public boolean insert(int v) {
		if (root == null) {
			// tree was empty, new leaf as root node
			root = new TreeNode(v);
			return true; // value successfully inserted
		} else {
			// insert value v recursively into non-empty tree
			return insertRec(root, v);
		}
	}

	/**
	 * recursively insert value v into the (sub-)tree starting with root r. It is
	 * assumed that the tree is not empty.
	 */
	private boolean insertRec(TreeNode r, int v) {
		if (v < r.value) {
			// value belongs to left subtree
			if (r.left == null) {
				// no left subtree, add new leaf als left subtree
				r.left = new TreeNode(v);
				return true;
			} else {
				// insert recursively into (non-empty) left subtree
				return insertRec(r.left, v);
			}
		} else if (v > r.value) {
			// value belongs to right subtree
			if (r.right == null) {
				// no right subtree, add new leaf als left subtree
				r.right = new TreeNode(v);
				return true;
			} else {
				// insert recursively into (non-empty) right subtree
				return insertRec(r.right, v);
			}
		} else { // (v == r.value)
			return false; // value already contained in the tree
		}
	}

	/**
	 * Search for value v in tree
	 * 
	 * @return node that contains v if value is contained in tree, otherwise null.
	 */
	public TreeNode searchNode(int v) {
		return searchNodeRek(root, v);
	}

	public TreeNode searchNodeRek(TreeNode r, int v) {
		if (r == null)
			return null;
		else {
			if (v < r.value)
				return searchNodeRek(r.left, v); // continue search in left subtree
			else if (v > r.value)
				return searchNodeRek(r.right, v); // continue search in right subtree
			else
				// v == r.value // value found
				return r;
		}
	}

	/** checks if tree is empty */
	public boolean isEmpty() {
		return (root == null);
	}

	/** computes height of tree */
	public int height() {
		return height(root);
	}

	private int height(TreeNode r) {
		if (r == null)
			return 0;
		else
			return 1 + Math.max(height(r.left), height(r.right));
	}

	/**
	 * prints the tree structure to the console
	 */
	public void print() {
		if (root != null) {
			print(root.left, "    ", true);
			System.out.println("+---" + root.value);
			print(root.right, "    ", false);
		} else {
			System.out.println("(empty tree)");
		}
	}

	/** auxiliary method for printing the tree to the console */
	private void print(TreeNode r, String prefix, boolean links) {
		if (r != null) {
			if (links)
				print(r.left, prefix + "    ", links);
			else
				print(r.left, prefix + "|   ", !links);

			System.out.println(prefix + "+---" + r.value);

			if (links)
				print(r.right, prefix + "|   ", !links);
			else
				print(r.right, prefix + "    ", links);

		}
	}



}
