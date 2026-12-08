import java.util.List;

public class User {

    private String username;
    private String email;
    private List<Media> purchaseMediaList;
    private List<Media> shoppingCart;

    public User() {

    }

    public User(String username, String email, List<Media> purchaseMediaList, List<Media> shoppingCart) {
        setUsername(username);
        setEmail(email);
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
        if (username.length() >= 4) {
            this.username = username;
        } else {
            System.out.println("Username length must be greater than or equal to 4");
        }
    }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email");
        }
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

        System.out.println("Total price: " + totalPrice + " SAR");
        System.out.println("Thank you for shopping...");
        shoppingCart.clear();
    }

    @Override
    public String toString() {
        return "username=" + username + ", email=" + email + ", purchaseMediaList=" + purchaseMediaList + ", shoppingCart=" + shoppingCart;
    }
}
