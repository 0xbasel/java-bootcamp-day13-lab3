public class Review {

    private String username;
    private int rating;
    private String comment;

    public Review() {

    }

    public Review(String comment, int rating, String username) {
        this.comment = comment;
        this.rating = rating;
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "username=" + username + ", rating=" + rating + ", comment=" + comment;
    }
}
