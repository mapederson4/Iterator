
public interface MovieObjectInterface extends Comparable<MovieObject> {
  
  // Constructor
  //
  // MovieProperties (String Title, String genre, int year, String country, int duration);
  //    this.title = title;
  //    this.genre = genre;
  //    this.year = year;
  //    this.country = country;
  //    this.duration = duration;
  // }
  //
  
  
  /**
   * Accesses the title of a single movie
   * @param data- the list of information about the movie
   * @return the title in the form of a string
   */
  public String getTitle();
  
  /**
   * Accesses the genre of a single movie
   * @param data- the list of information about the movie
   * @return the genre in the form of a string
   */
  public String getGenre();
  
  /**
   * Accesses the year of the movie
   * @param data- the list of information about the movie
   * @return the year in the form of an int
   */
  public int getYear();
  
  /**
   * Accesses the country of the movie
   * @param data- the list of information about the movie
   * @return the country in the form of a string
   */
  public String getCountry();
  
  /**
   * Accesses the duration of the movie
   * @param data- the list of information about the movie
   * @return the duration in the form of an int
   */
  public int getDuration();
  
}
