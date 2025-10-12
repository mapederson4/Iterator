import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public interface BackendInterface {
  
  /**
   * Constructor for an IndividualBackendInterface object which makes a back-end object with a tree 
   * instance that allows front end to interact with the tree through the methods provided
   * 
   * @param tree - tree instance in which IndividualMovieObjects (movie objects) will be added
   * and accessed from
   */
  //public IndividualBackendInterface(IterableMultiKeySortedCollectionInterface tree);
  

  /**
   * A method that reads data from a file at the filename specified by the user
   * 
   * @param fileName - file name of the file with the data to be read in 
   * @throws FileNotFoundException if file with specified file name was not found
   */
  public void readFile(String fileName) throws FileNotFoundException;
  
  /**
   * A method that searches through and returns a list of movies that are 
   * the minimum duration in the file
   * 
   * @return an arraylist of movie objects for movies that are the minimum duration in the file
   */
  public ArrayList<MovieObject> getShortestMovies();
  
  /**
   * A method that searches through and returns a list of movies that are between the minimum and 
   * maximum duration specified by the user
   * 
   * @param minDuration - minimum duration of movie to be searched for
   * @param maxDuration - maximum duration of movie to be searched for
   * @return an arraylist of movie objects of movies that are between the maximum and minimum duration
   * @throws IllegalArgumentException :
   *    if minDuration is null or negative
   *    if maxDuration is null or negative
   *    if minDuration > maxDuration
   */
  public ArrayList<MovieObject> getMoviesWithinInterval(int minDuration, int maxDuration) throws IllegalArgumentException;
  
}
