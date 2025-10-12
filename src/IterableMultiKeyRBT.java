// --== CS400 Fall 2023 File Header Information ==--
// Name: Marissa Pederson
// Email: mapederson4@wisc.edu
// Group: C16
// TA: Manas Trivedi
// Lecturer: Florian Heimerl
// Notes to Grader: --

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Stack;

/**
 * The interface implemented extends the SortedCollectionInterface to allow storing multiple values
 * for a single key, and to iterate over the keys and values stored in the data structure.
 */
public class IterableMultiKeyRBT<T extends Comparable<T>> extends
    RedBlackTree<KeyListInterface<T>> implements IterableMultiKeySortedCollectionInterface<T> {

  private Comparable<T> iterationStartPoint;
  private int numKeys;

  /**
   * Inserts value into tree that can store multiple objects per key by keeping lists of objects in
   * each node of the tree.
   * 
   * @param key object to insert
   * @return true if a new node was inserted, false if the key was added into an existing node
   */
  @Override
  public boolean insertSingleKey(T key) {

    KeyListInterface<T> keyList = new KeyList<>(key);

    if (this.isEmpty()) {
      this.insert(keyList);
      numKeys++;
      return true;
    }

    RedBlackTree.RBTNode<KeyListInterface<T>> currNode =
        (RedBlackTree.RBTNode<KeyListInterface<T>>) root;

    while (true) {
      int comparison = key.compareTo(currNode.data.iterator().next());

      if (comparison == 0) {
        // Key already exists in the key list
        this.findNode(currNode.data).data.addKey(key);
        numKeys++;
        return false;
      } else if (comparison < 0) {
        if (currNode.down[0] == null) { //confirms that needed key doesn't exist. Insert new keyList!
          this.insert(keyList);
          numKeys++;
          return true;
        } else {
          currNode =
              (RedBlackTree.RBTNode<KeyListInterface<T>>) this.findNode(currNode.data).down[0];
        }
      } else {
        if (currNode.down[1] == null) { //confirms that needed key don't exist. Insert new keyList!
          this.insert(keyList);
          numKeys++;
          return true;
        } else {
          currNode =
              (RedBlackTree.RBTNode<KeyListInterface<T>>) this.findNode(currNode.data).down[1];
        }
      }
    }
  }

  /**
   * @return the number of values in the tree.
   */
  @Override
  public int numKeys() {
    return numKeys;
  }

  /**
   * Returns an iterator that does an in-order iteration over the tree.
   * 
   * @return the iterator that traverses the tree using the startPoint if necessary
   */
  @Override
  public Iterator<T> iterator() {
    return new Iterator<T>() {
      private Stack<RedBlackTree.RBTNode<KeyListInterface<T>>> stack = getStartStack();
      private Iterator<T> currKeyIterator = null;

      @Override
      public boolean hasNext() {
        while ((currKeyIterator == null || !currKeyIterator.hasNext()) && !stack.isEmpty()) {
          RedBlackTree.RBTNode<KeyListInterface<T>> node = stack.pop(); // use stack
          currKeyIterator = node.data.iterator();
          if (node.down[1] != null) { // go to the unchecked right nodes missed when creating stack
            Node<KeyListInterface<T>> currNode = node.down[1];
   
            while (currNode != null) {
              stack.push((RedBlackTree.RBTNode<KeyListInterface<T>>) currNode);
              currNode = currNode.down[0];
            }
            
          }
        }
        return currKeyIterator != null && currKeyIterator.hasNext(); // keyList not empty
      }

      @Override
      public T next() {
        if (!hasNext()) { // Should not be able to access next element
          throw new NoSuchElementException();
        }
        return currKeyIterator.next();
      }
      
    };
    
  }

  /**
   * Helper method for iterator
   * 
   * @return a start stack of type BSTNode that the iterator uses to find all correct movies
   */
  public Stack<RedBlackTree.RBTNode<KeyListInterface<T>>> getStartStack() {
    Stack<RedBlackTree.RBTNode<KeyListInterface<T>>> stack = new Stack<>();
    RedBlackTree.RBTNode<KeyListInterface<T>> currNode =
        (RedBlackTree.RBTNode<KeyListInterface<T>>) root;

    if (iterationStartPoint == null) {
      // Initialize the stack with nodes along the path to the smallest key
      while (currNode != null) {
        stack.push(currNode);
        currNode = (RedBlackTree.RBTNode<KeyListInterface<T>>) currNode.down[0];
      }
    } else {
      // Initialize the stack with nodes with keys equal to or larger than the start point
      while (currNode != null) {
        int comparison = currNode.data.iterator().next().compareTo((T) iterationStartPoint);
        if (comparison >= 0) {
          stack.push(currNode);
          currNode = (RedBlackTree.RBTNode<KeyListInterface<T>>) currNode.down[0];
        } else {
          currNode = (RedBlackTree.RBTNode<KeyListInterface<T>>) currNode.down[1];
        }
      }
    }

    return stack;
    
  }



  /**
   * Sets the starting point for iterations. Future iterations will start at the starting point or
   * the key closest to it in the tree. This setting is remembered until it is reset. Passing in
   * null disables the starting point.
   * 
   * @param startPoint the start point to set for iterations
   */
  @Override
  public void setIterationStartPoint(Comparable<T> startPoint) {
    this.iterationStartPoint = startPoint;

  }

  @Override
  public void clear() {
    super.clear();
    this.numKeys = 0;
  }


  /**
   * This class tests the hasNext property of the iterator for correctness when faced with an empty
   * tree
   */
  @Test
  public void tester1() {
    IterableMultiKeyRBT<MovieObject> tree = new IterableMultiKeyRBT<>();
    Iterator<MovieObject> iterator = tree.iterator();
    try {
      if (iterator.hasNext()) {
        Assertions.fail();
      }
    } catch (NullPointerException e) {
      // test passes
    }
  }

  /**
   * This test confirms that the right number of movie objects are inserted into the tree
   */
  @Test
  public void tester2() {
    
    
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();
    MovieObject movie1 = new MovieObject("Daisy Jones", "Action", 2022, "USA", 90);
    MovieObject movie2 = new MovieObject("Star Wars", "Action", 2022, "USA", 80);
    MovieObject movie3 = new MovieObject("Avengers", "Action", 2022, "USA", 300);
    MovieObject movie4 = new MovieObject("Movie400", "Action", 2022, "USA", 100);
    MovieObject movie5 = new MovieObject("Movie300", "Action", 2022, "USA", 300);
    
    // Insert key lists with movie objects in a specific order
    tree.insertSingleKey(90);
    tree.insertSingleKey(80);
    tree.insertSingleKey(85);
    tree.insertSingleKey(300);
    tree.insertSingleKey(100);
    tree.insertSingleKey(400);
    
    System.out.println(tree.toLevelOrderString());

    // make sure the iterator can return them in order
    try {
      Iterator<Integer> iterator = tree.iterator();
      Assertions.assertTrue(iterator.hasNext());
      Assertions.assertEquals(80, iterator.next());
      Assertions.assertTrue(iterator.hasNext());
      Assertions.assertEquals(85, iterator.next());
      Assertions.assertTrue(iterator.hasNext());
      Assertions.assertEquals(90, iterator.next());
      Assertions.assertTrue(iterator.hasNext());
      Assertions.assertEquals(100, iterator.next());
      Assertions.assertTrue(iterator.hasNext());
      Assertions.assertEquals(300, iterator.next());
      Assertions.assertTrue(iterator.hasNext());
      Assertions.assertEquals(400, iterator.next());
      Assertions.assertFalse(iterator.hasNext());
    } catch (NullPointerException e) {
      Assertions.fail();
    }
    
    // make sure size and keys correctly update
    if (tree.size() != 6) {
      Assertions.fail();
    }
    
    if (tree.numKeys() != 6) {
      Assertions.fail();
    }
  }

  /**
   * This test confirms that movie objects are returned in order, from smallest to largest duration
   * if the movie objects are inserted in random orders, with duplicates.
   */
  @Test
  public void tester3() {
    IterableMultiKeyRBT<MovieObject> tree = new IterableMultiKeyRBT<>();
    MovieObject movie1 = new MovieObject("Daisy Jones", "Action", 2022, "USA", 90);
    MovieObject movie2 = new MovieObject("Star Wars", "Action", 2022, "USA", 80);
    MovieObject movie3 = new MovieObject("Cats", "Action", 2022, "USA", 80);
    MovieObject movie4 = new MovieObject("Avengers", "Action", 2022, "USA", 200);
    
    // Insert key lists with movie objects, and makes sure they return true or false
    // correctly depending upon duplicates
    if (tree.insertSingleKey(movie1) != true)  {
      Assertions.fail();
    }
    if (tree.insertSingleKey(movie2) != true) {
      Assertions.fail();
    }
    if (tree.insertSingleKey(movie3) != false) { // movie2 matches another duration
      Assertions.fail();
    }
    if (tree.insertSingleKey(movie4) != true) {
      Assertions.fail();
    }

    // checks for proper order using compareTo
    Iterator<MovieObject> iterator = tree.iterator();
    try {
      if (iterator.next().compareTo(movie2) != 0) {
        Assertions.fail();
      }

      if (iterator.next().compareTo(movie3) != 0) {
        Assertions.fail();
      }

      if (iterator.next().compareTo(movie1) != 0) {
        Assertions.fail();
      }

      if (iterator.next().compareTo(movie4) != 0) {
        Assertions.fail();
      }

    } catch (NullPointerException e) {
      Assertions.fail();
    }
    
    // make sure size and keys correctly update
    if (tree.size() != 3) {
      Assertions.fail();
    }
    
    if (tree.numKeys() != 4) {
      Assertions.fail();
    }

  }

  /**
   * This test confirms that when a start point is set, the iterator will correctly start at that
   * movie object and return the rest
   */
  @Test
  public void tester4() {
    IterableMultiKeyRBT<MovieObject> tree = new IterableMultiKeyRBT<>();
    MovieObject movie1 = new MovieObject("Daisy Jones", "Action", 2022, "USA", 90);
    MovieObject movie2 = new MovieObject("Star Wars", "Action", 2022, "USA", 80);
    MovieObject movie3 = new MovieObject("Cats", "Action", 2022, "USA", 80);
    MovieObject movie4 = new MovieObject("Avengers", "Action", 2022, "USA", 200);
    tree.setIterationStartPoint(movie3);
    
    // Insert key lists with movie objects
    tree.insertSingleKey(movie1);
    tree.insertSingleKey(movie2);
    tree.insertSingleKey(movie3);
    tree.insertSingleKey(movie4);

    Iterator<MovieObject> iterator = tree.iterator();
    try {
      if (iterator.next().compareTo(movie3) != 0) {
        Assertions.fail();
      }

   // checks if the iterator also handles the duplicates situation, even if the startPoint movie
   // was added after another duplicate in the list
      if (iterator.next().compareTo(movie2) != 0) {
        Assertions.fail();
      }
      
      if (iterator.next().compareTo(movie1) != 0) {
        Assertions.fail();
      }
      if (iterator.next().compareTo(movie4) != 0) {
        Assertions.fail();
      }
      
    } catch (NullPointerException e) {
      Assertions.fail();
    }

  }



}



