import java.util.List;

public class AcademicBook extends Book {

    private String subject;

    public AcademicBook() {

    }

    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, List<Review> reviews, String subject) {
        super(title, auteur, ISBN, price, stock, reviews);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String getMediaType() {
        if (getAverageRating() >= 5) {
            return "Bestselling AcademicBook";
        } else {
            return "AcademicBook";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", subject=" + subject;
    }
}
