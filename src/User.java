import java.util.List;

public class User {

    private String username;
    private String email;
    private List<Media> purchaseMediaList;
    private List<Media> shoppingCart;

    public User() {

    }

    public User(String username, String email, List<Media> purchaseMediaList, List<Media> shoppingCart) {
        this.username = username;
        this.email = email;
        this.purchaseMediaList = purchaseMediaList;
        this.shoppingCart = shoppingCart;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public List<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public List<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPurchaseMediaList(List<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public void setShoppingCart(List<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addToCart(Media media) {
        shoppingCart.add(media);
        System.out.println("Added " + media.getTitle() + " to cart");
    }

    public void removeFromCart(Media media) {
        shoppingCart.remove(media);
        System.out.println("Removed " + media.getTitle() + " from cart");
    }

    public void checkout() {
        if (shoppingCart.isEmpty()) {
            System.out.println("Your shopping cart is empty");
            return;
        }

        double totalPrice = 0;
        for (Media media : shoppingCart) {
            if (media instanceof Book book) {
                book.purchase(this);
            } else if (media instanceof Music music) {
                music.listen(this);
            } else if (media instanceof Movie movie) {
                movie.watch(this);
            }
            totalPrice += media.getPrice();
        }
        System.out.println("Total price: " + totalPrice);
        System.out.println("Thank you for shopping... good luck!");
        shoppingCart.clear();
    }

    @Override
    public String toString() {
        return "username=" + username + ", email=" + email + ", purchaseMediaList=" + purchaseMediaList + ", shoppingCart=" + shoppingCart;
    }
}
