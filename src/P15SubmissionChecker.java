                                       
import java.util.Iterator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

/**
* This class extends the IterableMultiKeyRBT class to run submission checks on it.
*/
public class P15SubmissionChecker extends IterableMultiKeyRBT<MovieObject> {

        /**
        * Creates an iterator for empty tree and checks if hasNext() returns
        * false.
        */
        @Test
        public void submissionCheckerEmptyTree() {
                IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();
        Assertions.assertTrue(tree.iterator().hasNext() == false);
        }

        /**
        * Inserts a single key into an empty tree, then and checks if an
        * iterator for the tree returns only this key. Also checks if both
        * numKeys() and size() return 1 for the tree. 
        */
        @Test
        public void submissionCheckerSingleKey() {
                IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();
                tree.insertSingleKey(1);
                Iterator<Integer> iter = tree.iterator();
                Assertions.assertEquals(1, iter.next());
                Assertions.assertFalse(iter.hasNext());
                Assertions.assertEquals(1, tree.numKeys());
                Assertions.assertEquals(1, tree.size());
        }
}