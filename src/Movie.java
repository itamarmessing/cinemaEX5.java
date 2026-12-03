public class Movie {
    public enum Genre {
        ACTION, COMEDY, DRAMA, UNKNOWN
    }
    private static int nextId = 1;
    private final int id;
    private String title;
    private int duration;
    private Genre genre;

    public Movie(String title, int duration, Genre genre) {
        this.id = nextId++;
        this.title = title;
        if(duration>0)
            this.duration = duration;
        else
            this.duration = 90;
        if(genre != null)
            this.genre =  genre;
        else
            this.genre = Genre.UNKNOWN;
    }
    public Movie(String title, int duration) {
        this(title, duration, null);
    }

    public int getDuration() {
        return duration;
    }
    public int getId() {
        return id;
    }
    public void setDuration(int duration) {
        if(duration>0)
            this.duration = duration;
    }
    public String toString() {
        return "id: " + id + " | title: " + title + " | duration: " + duration + "| Genre: " + genre;
    }
    public String getTitle() {
        return title;
    }
    public Genre getGenre() { return genre;}
}
