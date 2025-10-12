// --== CS400 Fall 2023 File Header Information ==--
// Name: Marissa Pederson
// Email: mapederson4@wisc.edu
// Group: C16
// TA: Manas Trivedi
// Lecturer: Florian Heimerl
// Notes to Grader: <optional extra notes>

public class RedBlackTree<T extends Comparable<T>> extends BinarySearchTree<T> {
  
  public static void main(String[] args) {
    // could add print statements for checker methods
  }


  protected static class RBTNode<T> extends Node<T> {
    public int blackHeight = 0;

    public RBTNode(T data) {
      super(data);
    }

    public RBTNode<T> getUp() {
      return (RBTNode<T>) this.up;
    }

    public RBTNode<T> getDownLeft() {
      return (RBTNode<T>) this.down[0];
    }

    public RBTNode<T> getDownRight() {
      return (RBTNode<T>) this.down[1];
    }
  }

  /**
   * After insertion, this method makes all necessary changes to the RedBlackTree so that
   * it is valid
   * @param node that has just been inserted into the tree
   */
  protected void enforceRBTreePropertiesAfterInsert(RBTNode<T> node) {

    // Case 1: The node is the root or has a black parent, no violations.
    if (node == root || node.getUp().blackHeight == 1) {
      return;
    }

    RBTNode<T> parent = node.getUp();
    RBTNode<T> grandParent = parent.getUp();
    RBTNode<T> aunt = null;

    if (parent.isRightChild()) {
      aunt = grandParent.getDownLeft();
    } else {
      aunt = grandParent.getDownRight();
    }

    // Case 2: aunt is red, we can recolor nodes.
    if (aunt != null && aunt.blackHeight == 0) {
      parent.blackHeight = 1;
      aunt.blackHeight = 1;
      grandParent.blackHeight = 0;
      enforceRBTreePropertiesAfterInsert(grandParent); // Recursively fix violations up the tree.
    } else {
      // Case 3: aunt is black or null, and node and parent are not in a straight line.
      if ((parent.isRightChild() && !node.isRightChild())
          || (!parent.isRightChild() && node.isRightChild())) {
        rotate(node, parent); // Perform a rotation to make them in a straight line.
        // Update parent after rotation.
        parent = node;
      }

      // Case 4: Recolor and rotate to fix violations.
      parent.blackHeight = 1;
      grandParent.blackHeight = 0;
      rotate(parent, grandParent);

    }
    

  }



  /**
   * This method takes in data places it into a node and then inserts that node to its
   * proper location in the tree
   * 
   * @return true if the insertion was successful, otherwise false
   */
  public boolean insert(T key) throws NullPointerException {

    if (key == null) {
      throw new NullPointerException("key is null");
    }

    RBTNode<T> node = new RBTNode<>(key);
    insertHelper(node);
    enforceRBTreePropertiesAfterInsert(node);

    RBTNode<T> rbtRoot = (RBTNode<T>) root;
    rbtRoot.blackHeight = 1;
    
    return true;
  }
    

}
