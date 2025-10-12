import java.util.LinkedList;
import java.util.Stack;


/**
 * Binary Search Tree implementation with a Node inner class for representing
 * the nodes of the tree. We will turn this Binary Search Tree into a self-balancing
 * tree as part of project 1 by modifying its insert functionality.
 * In week 0 of project 1, we will start this process by implementing tree rotations.
 */
public class BinarySearchTree<T extends Comparable<T>> implements SortedCollectionInterface<T> {

    /**
     * This class represents a node holding a single value within a binary tree.
     */
    protected static class Node<T> {
        public T data;

        // up stores a reference to the node's parent
        public Node<T> up;
        // The down array stores references to the node's children:
        // - down[0] is the left child reference of the node,
        // - down[1] is the right child reference of the node.
        // The @SupressWarning("unchecked") annotation is use to supress an unchecked
        // cast warning. Java only allows us to instantiate arrays without generic
        // type parameters, so we use this cast here to avoid future casts of the
        // node type's data field.
        @SuppressWarnings("unchecked")
        public Node<T>[] down = (Node<T>[])new Node[2];
        public Node(T data) { this.data = data; }
        
        /**
         * @return true when this node has a parent and is the right child of
         * that parent, otherwise return false
         */
        public boolean isRightChild() {
            return this.up != null && this.up.down[1] == this;
        }

    }

    protected Node<T> root; // reference to root node of tree, null when empty
    protected int size = 0; // the number of values in the tree

    /**
     * Inserts a new data value into the tree.
     * This tree will not hold null references, nor duplicate data values.
     * @param data to be added into this binary search tree
     * @return true if the value was inserted, false if is was in the tree already
     * @throws NullPointerException when the provided data argument is null
     */
    public boolean insert(T data) throws NullPointerException {
        if (data == null)
            throw new NullPointerException("Cannot insert data value null into the tree.");
        return this.insertHelper(new Node<>(data));
    }

    /**
     * Performs a naive insertion into a binary search tree: adding the new node
     * in a leaf position within the tree. After this insertion, no attempt is made
     * to restructure or balance the tree.
     * @param node the new node to be inserted
     * @return true if the value was inserted, false if is was in the tree already
     * @throws NullPointerException when the provided node is null
     */
    protected boolean insertHelper(Node<T> newNode) throws NullPointerException {
        if(newNode == null) throw new NullPointerException("new node cannot be null");

        if (this.root == null) {
            // add first node to an empty tree
            root = newNode;
            size++;
            return true;
        } else {
            // insert into subtree
            Node<T> current = this.root;
            while (true) {
                int compare = newNode.data.compareTo(current.data);
                if (compare == 0) {
                    return false;
                } else if (compare < 0) {
                    // insert in left subtree
                    if (current.down[0] == null) {
                        // empty space to insert into
                        current.down[0] = newNode;
                        newNode.up = current;
                        this.size++;
                        return true;
                    } else {
                        // no empty space, keep moving down the tree
                        current = current.down[0];
                    }
                } else {
                    // insert in right subtree
                    if (current.down[1] == null) {
                        // empty space to insert into
                        current.down[1] = newNode;
                        newNode.up = current;
                        this.size++;
                        return true;
                    } else {
                        // no empty space, keep moving down the tree
                        current = current.down[1]; 
                    }
                }
            }
        }
    }

    /**
     * Performs the rotation operation on the provided nodes within this tree. When the provided
     * child is a left child of the provided parent, this method will perform a right rotation. When
     * the provided child is a right child of the provided parent, this method will perform a left
     * rotation. When the provided nodes are not related in one of these ways, this method will
     * throw an IllegalArgumentException.
     * 
     * @param child  is the node being rotated from child to parent position (between these two node
     *               arguments)
     * @param parent is the node being rotated from parent to child position (between these two node
     *               arguments)
     * @throws IllegalArgumentException when the provided child and parent node references are not
     *                                  initially (pre-rotation) related that way
     */
    protected void rotate(Node<T> child, Node<T> parent) throws IllegalArgumentException {
      
    if (child == null || parent == null) {
        throw new IllegalArgumentException("Child and parent nodes cannot be null.");
    }

    if (child.up != parent) {
        throw new IllegalArgumentException("Child and parent nodes are not related.");
    }

    boolean childIsLeft = parent.down[0] == child;
    boolean childIsRight = parent.down[1] == child;

    if (!childIsLeft && !childIsRight) {
        throw new IllegalArgumentException("Child is not a direct child of the parent.");
    }

    Node<T> grandparent = parent.up;

    if (childIsLeft) {
        // Perform a right rotation
        parent.down[0] = child.down[1];
        if (child.down[1] != null) {
            child.down[1].up = parent;
        }
        child.down[1] = parent;
    } else if (childIsRight) {
        // Perform a left rotation
        parent.down[1] = child.down[0];
        if (child.down[0] != null) {
            child.down[0].up = parent;
        }
        child.down[0] = parent;
    }

    child.up = grandparent;

    if (grandparent != null) {
        if (grandparent.down[0] == parent) {
            grandparent.down[0] = child;
        } else if (grandparent.down[1] == parent) {
            grandparent.down[1] = child;
        }
    } else {
        // If there is no grandparent, this means 'parent' was the root of the tree.
        // Update the new root to be 'child'.
        root = child;
    }

    parent.up = child;

    }

    /**
     * Get the size of the tree (its number of nodes).
     * @return the number of nodes in the tree
     */
    public int size() {
        return size;
    }

    /**
     * Method to check if the tree is empty (does not contain any node).
     * @return true of this.size() returns 0, false if this.size() != 0
     */
    public boolean isEmpty() {
        return this.size() == 0;
    }

    /**
     * Checks whether the tree contains the value *data*.
     * @param data a comparable for the data value to check for
     * @return true if *data* is in the tree, false if it is not in the tree
     */
    public boolean contains(Comparable<T> data) {
        // null references will not be stored within this tree
        if (data == null) {
            throw new NullPointerException("This tree cannot store null references.");
        } else {
            Node<T> nodeWithData = this.findNode(data);
            // return false if the node is null, true otherwise
            return (nodeWithData != null);
        }
    }

    /**
     * Removes all keys from the tree.
     */
    public void clear() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Helper method that will return the node in the tree that contains a specific
     * key. Returns null if there is no node that contains the key.
     * @param data the data value for which we want to find the node that contains it
     * @return the node that contains the data value or null if there is no such node
     */
    protected Node<T> findNode(Comparable<T> data) {
        Node<T> current = this.root;
        while (current != null) {
            int compare = data.compareTo(current.data);
            if (compare == 0) {
                // we found our value
                return current;
            } else if (compare < 0) {
                if (current.down[0] == null) {
                    // we have hit a null node and did not find our node
                    return null;
                }
                // keep looking in the left subtree
                current = current.down[0];
            } else {
                if (current.down[1] == null) {
                    // we have hit a null node and did not find our node
                    return null;
                }
                // keep looking in the right subtree
                current = current.down[1];
            }
        }
        return null;
    }

    /**
     * This method performs an inorder traversal of the tree. The string 
     * representations of each data value within this tree are assembled into a
     * comma separated string within brackets (similar to many implementations 
     * of java.util.Collection, like java.util.ArrayList, LinkedList, etc).
     * @return string containing the ordered values of this tree (in-order traversal)
     */
    public String toInOrderString() {
        // generate a string of all values of the tree in (ordered) in-order
        // traversal sequence
        StringBuffer sb = new StringBuffer();
        sb.append("[ ");
        if (this.root != null) {
            Stack<Node<T>> nodeStack = new Stack<>();
            Node<T> current = this.root;
            while (!nodeStack.isEmpty() || current != null) {
                if (current == null) {
                    Node<T> popped = nodeStack.pop();
                    sb.append(popped.data.toString());
                    if(!nodeStack.isEmpty() || popped.down[1] != null) sb.append(", ");
                    current = popped.down[1];
                } else {
                    nodeStack.add(current);
                    current = current.down[0];
                }
            }
        }
        sb.append(" ]");
        return sb.toString();
    }

    /**
     * This method performs a level order traversal of the tree. The string
     * representations of each data value
     * within this tree are assembled into a comma separated string within
     * brackets (similar to many implementations of java.util.Collection).
     * This method will be helpful as a helper for the debugging and testing
     * of your rotation implementation.
     * @return string containing the values of this tree in level order
     */
    public String toLevelOrderString() {
        StringBuffer sb = new StringBuffer();
        sb.append("[ ");
        if (this.root != null) {
            LinkedList<Node<T>> q = new LinkedList<>();
            q.add(this.root);
            while(!q.isEmpty()) {
                Node<T> next = q.removeFirst();
                if(next.down[0] != null) q.add(next.down[0]);
                if(next.down[1] != null) q.add(next.down[1]);
                sb.append(next.data.toString());
                if(!q.isEmpty()) sb.append(", ");
            }
        }
        sb.append(" ]");
        return sb.toString();
    }

    public String toString() {
        return "level order: " + this.toLevelOrderString() +
                "\nin order: " + this.toInOrderString();
    }

    // Implement at least 3 tests using the methods below. You can
    // use your notes from lecture for ideas of rotation examples to test with.
    // Make sure to include rotations at the root of a tree in your test cases.
    // Give each of the methods a meaningful header comment that describes what is being
    // tested and make sure your tests have inline comments that help with reading your test code.
    // If you'd like to add additional tests, then name those methods similar to the ones given below.
    // Eg: public static boolean test4() {}
    // Do not change the method name or return type of the existing tests.
    // You can run your tests through the static main method of this class.

    
    /**
     * This method makes sure that the rotation method correctly throws an IllegalArgumentException
     * if the relationship between the two given nodes is not correct, or if the values are null
     * 
     * @return true if all cases pass, otherwise false
     */
    public static boolean test1() {
      
      BinarySearchTree<Integer> bst = new BinarySearchTree<>();
      bst.insert(10);
      bst.insert(9);
      bst.insert(8);
      bst.insert(7);
      bst.insert(6);
      bst.insert(5);
      bst.insert(11);
      bst.insert(12);
      bst.insert(13);
      
      Node<Integer> root = bst.root;
      Node<Integer> left = bst.findNode(9);
      Node<Integer> leftLeft = bst.findNode(8);
      
      // test 2 values that are not the correct parent-child relationship
      // grandparent-grandchild relationship
      try {
        bst.rotate(leftLeft, root);
        return false; //exception was not caught
        
      } catch (IllegalArgumentException e){
        // test passed
      }
      
      // child is parent and parent is child as input
      try {
        bst.rotate(root, left);
        return false;
      } catch (IllegalArgumentException e) {
        // test passed
      }
      
      // test a null value as input
      bst.root = null;
      root = bst.root;
      
      try {
        bst.rotate(left, root);
        return false; //exception was not caught
        
      } catch (IllegalArgumentException e){
        // test passed
      }
      
        return true;
    }
    
    
    /**
     * This method tests right rotation and left rotation at the root of a binary search
     * tree, to confirm the rotation method properly adjusts all connections
     * 
     * @return true if the test cases pass, otherwise false
     */
    public static boolean test2() {
      
      // test right rotation at the root
      BinarySearchTree<Integer> bst = new BinarySearchTree<>();
      bst.insert(10);
      bst.insert(12);
      bst.insert(13);
      bst.insert(11);
      bst.insert(5);
      bst.insert(6);
      bst.insert(3);
      
      Node<Integer> root = bst.findNode(10);
      Node<Integer> left = bst.findNode(5);
      Node<Integer> leftLeft = bst.findNode(3);
      
      try {
        bst.rotate(left, root);
        
        // check all of the correct connections in the BST
        if ((left.down[1].data != 10) || (left.down[0].data != 3) || (root.down[0].data != 6) || 
            (root.down[1].data != 12)) {
          return false;
        }
        
        // more efficient checking method
        if (!bst.toLevelOrderString().equals("[ 5, 3, 10, 6, 12, 11, 13 ]")) {
          return false;
        }
        
      } catch (IllegalArgumentException e) { 
        return false; // test failed
      }
      
     //test left rotation at the root
      BinarySearchTree<Integer> bst3 = new BinarySearchTree<>();
      bst3.insert(10);
      bst3.insert(12);
      bst3.insert(13);
      bst3.insert(11);
      bst3.insert(5);
      bst3.insert(6);
      bst3.insert(3);
      
      Node<Integer> root3 = bst3.findNode(10);
      Node<Integer> right = bst3.findNode(12);
      Node<Integer> rightRight = bst3.findNode(13);
      
      try {
        bst3.rotate(right, root3);
        
        // check all of the correct connections in the BST
        if ((right.down[0].data != 10) || (right.down[1].data != 13) || (root3.down[0].data != 5) ||
            (root3.down[1].data != 11)) {
          return false;
        }
        
        // more efficient checking method
        if (!bst3.toLevelOrderString().equals("[ 12, 10, 13, 5, 11, 3, 6 ]")) { 
          return false;
        }
        
      } catch (IllegalArgumentException e) {
        return false; // test failed
      }
      
        return true;
    }
    
    /**
     * The following test confirms that both left and right rotations not at the root are executed 
     * successfully
     * 
     * @return true if the test passes, otherwise false
     */
    public static boolean test3() {
      
      // test left rotation, not at the root
      BinarySearchTree<Integer> bst = new BinarySearchTree<>();
      bst.insert(10);
      bst.insert(15);
      bst.insert(13);
      bst.insert(18);
      bst.insert(5);
      bst.insert(6);
      bst.insert(3);
      bst.insert(20);
      bst.insert(21);
      bst.insert(17);
      
      Node<Integer> root = bst.findNode(10);
      Node<Integer> right = bst.findNode(15);
      Node<Integer> right2 = bst.findNode(18);
      Node<Integer> right3 = bst.findNode(20);
      
      try {
        bst.rotate(right2, right);
        
        // check all of the correct connections
        if ((right2.down[0].data != 15) || (right2.up.data != 10) || (right2.down[1].data != 20)
            || (right.down[1].data != 17) || (right.down[0].data != 13) || 
            (right3.down[1].data != 21)) {
          return false;
        }
        
        // more efficient checking method
        if (!bst.toLevelOrderString().equals("[ 10, 5, 18, 3, 6, 15, 20, 13, 17, 21 ]")) {
          return false;
        }
        
      } catch (IllegalArgumentException e) {
        return false; // test failed
      }
      
      // test right rotation, not at the root
      BinarySearchTree<Integer> bst2 = new BinarySearchTree<>();
      bst2.insert(20);
      bst2.insert(15);
      bst2.insert(17);
      bst2.insert(12);
      bst2.insert(13);
      bst2.insert(10);
      bst2.insert(5);
      bst2.insert(30);
      
      Node<Integer> root2 = bst2.findNode(20);
      Node<Integer> left = bst2.findNode(15);
      Node<Integer> left2 = bst2.findNode(12);
      Node<Integer> left3 = bst2.findNode(10);
      
      try {
        bst2.rotate(left2, left);
        
        // check all of the correct connections
        if ((left2.up.data != 20) || (left2.down[0].data != 10) || (left2.down[1].data != 15) 
            || (root2.down[1].data != 30) || (left.down[0].data != 13) || (left.down[1].data != 17)
            || (left3.down[0].data != 5)) {
          return false;
        }
        
        // more efficient checking method
        if (!bst2.toLevelOrderString().equals("[ 20, 12, 30, 10, 15, 5, 13, 17 ]")) {
          return false;
        }
        
      } catch (IllegalArgumentException e){
        return false; // test failed
      }
      
        return true;
    }
    
    /**
     * Main method to run tests. If you'd like to add additional test methods, add a line for each
     * of them.
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("Test 1 passed: " + test1());
        System.out.println("Test 2 passed: " + test2());
        System.out.println("Test 3 passed: " + test3());
    }

}
