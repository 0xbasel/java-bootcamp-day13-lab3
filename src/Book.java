import java.util.List;

public class Book extends Media {

    private int stock;
    private List<Review> reviews;

    public Book() {

    }

    public Book(String title, String auteur, String ISBN, double price, int stock, List<Review> reviews) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.reviews = reviews;
    }

    public int getStock() {
        return stock;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public void addReview(Review r) {
        reviews.add(r);
        System.out.println("Added review '" + r.getComment() + "' to book + " + getTitle());
    }

    public double getAverageRating() {
        double sum = 0;
        for (Review r : reviews) {
            sum += r.getRating();
        }
        return sum / reviews.size();
    }

    public void purchase(User user) {
        if (stock > 0) {
            user.getPurchaseMediaList().add(this);
            System.out.println("You have purchased " + getTitle() + " book");
            stock--;
        } else {
            System.out.println(getTitle() + " not available in the stock right now");
        }
    }

    public boolean isBestSeller() {
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity) {
        if (quantity > 0) {
            stock = quantity;
        } else {
            System.out.println("Quantity should be above 0");
        }
    }

    @Override
    public String getMediaType() {
        if (isBestSeller()) {
            return "Bestselling Book";
        } else {
            return "Book";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", stock=" + stock + ", reviews=" + reviews;
    }
}
