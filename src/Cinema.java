public class Cinema {
    private String name;
    private Movie[] movies;
    private Screening[] screenings = new Screening[20];

    public Cinema(String name) {
        this.name = name;
        this.movies = new Movie[10];
    }
    public boolean addMovie(Movie movie) {
        if (movie == null ) {
            return false;
        }
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] == null) {
                movies[i] = movie;
                return true;
            }
        }
        return false;
    }
    public Movie findMovie(String title){
    if (title == null) {
        return null;
    }
    for (int i = 0; i < movies.length; i++) {
        if (movies[i] != null &&movies[i].getTitle().equalsIgnoreCase(title)) {
            return movies[i];
        }
    }
    return null;
    }
    public void printMovies() {
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null)
                System.out.println(movies[i]);
        }
    }

    public void printMovies(Movie.Genre genre) {
        if (genre == null) {
            return;
        }
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null && movies[i].getGenre() == genre) {
                System.out.println(movies[i]);
            }
        }
    }
    public double getAverageDuration(){

        int total=0;
        int count=0;
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null) {
            total += movies[i].getDuration();
            count++;
            }
        }
        if(count==0)
            return 0;
        return (double)(total/count);
    }

   public boolean addScreening(Screening screening) {
       if (screening == null ||!containsMovie(screening.getMovie())||findScreening(screening.getId())!=null)
           return false;
       for (int i = 0; i < screenings.length; i++) {
           if (screenings[i] == null) {
               screenings[i] = screening;
               return true;
           }
       }
       return false;
   }
    private boolean containsMovie(Movie movie) {
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] != null&&movies[i] == movie) {
                return true;
            }
        }
        return false;
    }

   public Screening findScreening(int id) {
       for (int i = 0; i < screenings.length; i++) {
           if (screenings[i] != null && screenings[i].getId() == id) {
               return screenings[i];
           }
       }
       return null;

   }
public void printScreenings(){
    for (int i = 0; i < screenings.length; i++) {
        if (screenings[i] != null) {
            System.out.println(screenings[i]);
        }
    }
}

public void printScreenings(Movie movie){
    if (movie == null) {
        return;
    }
    for (int i = 0; i < screenings.length; i++) {
        if (screenings[i] != null&&screenings[i].getMovie()==movie) {
            System.out.println(screenings[i]);
        }
    }
}

public boolean removeMovie(int id) {
     for (int i = 0; i < movies.length; i++) {
         if (movies[i] != null && movies[i].getId() == id) {
             movies[i] = null;
             return true;
         }
      }
     return false;
}









}
