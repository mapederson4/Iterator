import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Backend implements BackendInterface {

  private IterableMultiKeySortedCollectionInterface<MovieObject> tree;
  // public ArrayList<MovieObject> fakeTree; // temporary use for testing purposes

  /**
   * Constructor for an IndividualBackendInterface object which makes a back-end object with a tree
   * instance that allows front end to interact with the tree through the methods provided
   * 
   * @param IterableMultiKeySortedCollectionInterface<MovieObject> a tree passed into the
   *                                                               constructor as an argument
   * 
   * @param tree                                                   - tree instance in which
   *                                                               IndividualMovieObjects will be
   *                                                               added and accessed from
   */
  public Backend(IterableMultiKeySortedCollectionInterface<MovieObject> tree) {
    this.tree = tree;
    //fakeTree = new ArrayList<>(); // temporary use for testing
  }

  /**
   * A method that reads data from a file at the filename specified by the user
   * 
   * @param fileName - file name of the file with the data to be read in
   * @throws FileNotFoundException if file with specified file name was not found
   */
  @Override
  public void readFile(String fileName) throws FileNotFoundException {
    
    if (fileName == null) {
      throw new FileNotFoundException("File not found");
  }

  try {
      FileReader fileReader = new FileReader(fileName);
      Scanner scnr = new Scanner(fileReader);

      if (scnr.hasNextLine()) {
          scnr.nextLine(); // Skip the title line
      }

      while (scnr.hasNextLine()) {
          String line = scnr.nextLine();

          // Split the line using a CSV parser
          List<String> attributes = parseCSVLine(line);

          if (attributes.size() >= 5) {
              // Extract values based on the provided CSV rules
              String title = handleQuotedField(attributes.get(1));
              int year = Integer.parseInt(attributes.get(2));
              String genre = attributes.get(3);
              int duration = Integer.parseInt(attributes.get(4));
              String country = handleQuotedField(attributes.get(5));

              MovieObject movie = new MovieObject(title, genre, year, country, duration);
              // fakeTree.add(movie); // temporary use for testing
              tree.insertSingleKey(movie);
          }
      }
  } catch (FileNotFoundException e) {
      e.printStackTrace();
  }
    
}

  private List<String> parseCSVLine(String line) {
    List<String> parts = new ArrayList<>();
    StringBuilder currentField = new StringBuilder();
    boolean insideQuotes = false;

    for (int i = 0; i < line.length(); i++) {
        char c = line.charAt(i);
        
        if (c == '\"') {
            insideQuotes = !insideQuotes;
        }
        
        if (c == ',' && !insideQuotes) {
            parts.add(currentField.toString());
            currentField.setLength(0);
        } else {
            currentField.append(c);
        }
    }

    parts.add(currentField.toString());
    return parts;
}

   /**
   * Helper method if the string is in quoted fields
   * @param field to have quotes removed
   * @return the field without quotes, if they needed to be removed
   */
   private String handleQuotedField(String field) {
     // Remove surrounding quotes then replace double quotes with single ones
     if (field.startsWith("\"") && field.endsWith("\"")) {
         field = field.substring(1, field.length() - 1);
         field = field.replace("\"\"", "\"");
     }
     return field;
 }

  /**
   * A method that searches through and returns a list of movies that are the minimum duration in
   * the file
   * 
   * @return an arraylist of movie objects for movies that are the minimum duration in the file
   */
  @Override
  public ArrayList<MovieObject> getShortestMovies() {
    ArrayList<MovieObject> result = new ArrayList<>();
    int shortestDuration = Integer.MAX_VALUE;

    Iterator<MovieObject> iterator = tree.iterator(); // Initialize the iterator

    while (iterator.hasNext()) {
      MovieObject currentMovie = iterator.next();
      int currentDuration = currentMovie.getDuration();

      if (currentDuration < shortestDuration) {
        result.clear();
        shortestDuration = currentDuration;
        result.add(currentMovie); // Add the current movie as it's the new shortest
      } else if (currentDuration == shortestDuration) {
        result.add(currentMovie); // Add the current movie with the same duration
      }
    }

    return result;

  }

  /**
   * A method that searches through and returns a list of movies that are between the minimum and
   * maximum duration specified by the user
   * 
   * @param minDuration - minimum duration of movie to be searched for
   * @param maxDuration - maximum duration of movie to be searched for
   * @return an arraylist of movie objects of movies that are between the maximum and minimum
   *         duration
   * @throws IllegalArgumentException : if minDuration is null or negative if maxDuration is null or
   *                                  negative if minDuration > maxDuration
   */
  @Override
  public ArrayList<MovieObject> getMoviesWithinInterval(int minDuration, int maxDuration)
      throws IllegalArgumentException {

    if (minDuration > maxDuration || minDuration < 0 || maxDuration < 0) {
      throw new IllegalArgumentException("Invalid inputs");
    }

    ArrayList<MovieObject> list = new ArrayList<>();
    Iterator<MovieObject> iterator = tree.iterator(); // Initialize the iterator

    while (iterator.hasNext()) {
      MovieObject movie = iterator.next();
      if (movie.getDuration() >= minDuration && movie.getDuration() <= maxDuration) {
        list.add(movie);
      }
    }

    return list;

  }

}
