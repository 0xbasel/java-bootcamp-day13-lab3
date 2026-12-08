import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {

    private int duration;   // the duration in minutes

    public Movie() {

    }

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {
        user.getPurchaseMediaList().add(this);
        System.out.println("You have watched " + getTitle());
    }

    public List<Movie> recommendedSimilarMovies(List<Movie> movieCatalog) {
        List<Movie> similarMovies = new ArrayList<>();
        for (Movie m : movieCatalog) {
            if (m.getAuteur().equalsIgnoreCase(getAuteur())) {
                similarMovies.add(m);
            }
        }
        return similarMovies;
    }

    @Override
    public String getMediaType() {
        if (duration >= 120) {
            return "Long Movie";
        } else {
            return "Movie";
        }
    }

    @Override
    public String toString() {
        return super.toString() + " duration=" + duration;
    }
}
