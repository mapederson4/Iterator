
public class MovieObject implements MovieObjectInterface{
  
  String title;
  String genre;
  int year;
  String country;
  int duration;
  
  /**
   * Constructor for an IndividualMovieObject object which creates an object for every movie in the
   * dataset (in a file provided by the user) and sets the properties of each movie object with 
   * information from arguments passed into the constructor
   * 
   * All of the parameters are information already in the dataset
   * 
   * @param title - title of movie
   * @param genre - genre of movie
   * @param year - year movie was made
   * @param country - country of origin of movie
   * @param duration - duration of movie
   */
  public MovieObject(String title, String genre, int year, String country, 
      int duration) {
     this.title = title;
     this.genre = genre;
     this.year = year;
     this.country = country;
     this.duration = duration;
  }

  /**
   * Accesses the title of a single movie
   * @param data- the list of information about the movie
   * @return the title in the form of a string
   */
  @Override
  public String getTitle() {
    return this.title;
  }

  /**
   * Accesses the genre of a single movie
   * @param data- the list of information about the movie
   * @return the genre in the form of a string
   */
  @Override
  public String getGenre() {
    return this.genre;
  }

  /**
   * Accesses the year of the movie
   * @param data- the list of information about the movie
   * @return the year in the form of an int
   */
  @Override
  public int getYear() {
    return this.year;
  }

  /**
   * Accesses the country of the movie
   * @param data- the list of information about the movie
   * @return the country in the form of a string
   */
  @Override
  public String getCountry() {
    return this.country;
  }

  /**
   * Accesses the duration of the movie
   * @param data- the list of information about the movie
   * @return the duration in the form of an int
   */
  @Override
  public int getDuration() {
    return this.duration;
  }
  
  /**
   * returns a string of the attributes of the movie object for testing purposes
   * 
   * @return a string to represent the movie
   */
  @Override
  public String toString() { // for testing purposes
    String string = this.title + " " + this.genre + " " + this.year + " " + this.country + " "
        + this.duration;
    return string;
  }

  /**
   * Compares movie objects
   * 
   * @return 1 if the movies duration is greater, -1 if it is less, or 0 if it is the same
   */
  @Override
  public int compareTo(MovieObject o) {
    if (this.getDuration() < o.getDuration()) {
      return -1;
    } else if (this.getDuration() > o.getDuration()) {
      return 1;
    }
    
    return 0;
  }

}
