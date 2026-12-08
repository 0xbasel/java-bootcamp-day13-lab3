import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Effective Java (3rd Edition)", "Joshua Bloch", "978-0134685991", 192.71, 10, new ArrayList<>());
        Book book2 = new Book("Atomic Habits", "James Clear", "978-1847941831", 70.43, 3, new ArrayList<>());

        AcademicBook academicBook1 = new AcademicBook("Introduction to Algorithms (4th Edition)", "Ronald Rivest", "978-0262046305", 600, 100, new ArrayList<>(), "Algorithms");
        AcademicBook academicBook2 = new AcademicBook("Clean Architecture: A Craftsman's Guide to Software Structure and Design", "Robert Cecil Martin", "978-0134494166", 0, 5, new ArrayList<>(), "Software Architecture");

        Novel novel1 = new Novel("Project Hail Mary (Deluxe Edition)", "Andy Weir", "979-8217374274", 200, 80, new ArrayList<>(), "Science Fiction");
        Novel novel2 = new Novel("1984", "George Orwell", "978-0451524935", 44.66, 1000, new ArrayList<>(), "Science Fiction");

        Movie movie1 = new Movie("The Odyssey", "Christopher Nolan", "976-034234213", 240, 180);
        Movie movie2 = new Movie("The Dark Knight", "Christopher Nolan", "976-034234324", 200, 176);

        Music music1 = new Music("Fun Music", "Basel", "N/A", 999, "Basel");
        Music music2 = new Music("Not Fun Music", "Khalid", "N/A", 9, "Khalid");

        List<Media> mediaList = new ArrayList<>(List.of(book1, book2, academicBook1, academicBook2, novel1, novel2, movie1, movie2, music1, music2));

        Store store = new Store(new ArrayList<>(), mediaList);

        System.out.println("""
                ================================
                Welcome to our Online Media Store
                We sell books, movies and musics
                ================================
                """);

        System.out.println("First of all please create your user!");

        Scanner in = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = in.nextLine();

        System.out.print("Enter email: ");
        String email = in.nextLine();

        User user = new User(username, email, new ArrayList<>(), new ArrayList<>());

        store.addUser(user);

        System.out.println("""
                ================================
                Thank you for entering your username and email!
                ================================""");

        while (true) {
            try {
                System.out.println("""
                        What option do you want:
                            1. Add an item to your shopping cart
                            2. Remove item from your shopping cart
                            3. Leave review for a book
                            4. Recommend similar movies
                            5. Generate playlist
                            6. Display registered users
                            7. Search for a book
                            8. Checkout
                            9. Exit""");
                int option = in.nextInt();

                if (option < 1 || option > 9) {
                    System.out.println("Please enter a valid option from 1 to 9");
                    continue;
                }

                if (option == 1) {
                    store.displayMedias();

                    System.out.println(store.getMediaList().size() + 1 + ". To Exit and Back to Main Menu");

                    System.out.print("Please choose one of them: ");
                    int mediaOption = in.nextInt();

                    if (mediaOption == store.getMediaList().size() + 1) {
                        System.out.println("You decided to exit the buy menu");
                        continue;
                    }

                    if (mediaOption < 1 || mediaOption > store.getMediaList().size()) {
                        System.out.println("Please enter a media option from 1 to " + store.getMediaList().size());
                        continue;
                    }

                    user.addToCart(store.getMediaList().get(mediaOption - 1));
                } else if (option == 2) {
                    if (user.getShoppingCart().isEmpty()) {
                        System.out.println("Your shopping cart is empty");
                        continue;
                    }

                    System.out.println("Your shopping cart:");
                    for (int i = 0; i < user.getShoppingCart().size(); i++) {
                        Media cartItem = user.getShoppingCart().get(i);
                        System.out.println(i + 1 + ". " + cartItem);
                    }

                    System.out.println(user.getShoppingCart().size() + 1 + ". To Exit and Back to Main Menu");

                    System.out.print("Please choose one of them: ");
                    int cartOption = in.nextInt();

                    if (cartOption == user.getShoppingCart().size() + 1) {
                        System.out.println("You decided to exit the current menu");
                        continue;
                    }

                    if (cartOption < 1 || cartOption > user.getShoppingCart().size()) {
                        System.out.println("Please enter a cart option to remove from 1 to " + user.getShoppingCart().size());
                        continue;
                    }

                    user.removeFromCart(user.getShoppingCart().get(cartOption - 1));
                } else if (option == 3) {
                    for (int i = 0; i < store.getBookList().size(); i++) {
                        Book book = store.getBookList().get(i);
                        System.out.println(i + 1 + ". " + book);
                    }

                    System.out.println(store.getBookList().size() + 1 + ". To Exit and Back to Main Menu");

                    System.out.print("Please choose a book from the list to review: ");
                    int reviewOption = in.nextInt();

                    if (reviewOption == store.getBookList().size() + 1) {
                        System.out.println("You decided to exit the current menu");
                        continue;
                    }

                    if (reviewOption < 1 || reviewOption > store.getBookList().size()) {
                        System.out.println("Please enter a review option from 1 to " + store.getBookList().size());
                        continue;
                    }

                    Book book = store.getBookList().get(reviewOption - 1);

                    System.out.print("Enter comment: ");
                    in.nextLine();
                    String comment = in.nextLine();

                    System.out.print("Enter rating: ");
                    int rating = in.nextInt();

                    Review review = new Review(comment, rating, username);
                    book.addReview(review);
                } else if (option == 4) {
                    for (int i = 0; i < store.getMovieList().size(); i++) {
                        Movie movie = store.getMovieList().get(i);
                        System.out.println(i + 1 + ". " + movie);
                    }

                    System.out.println(store.getMovieList().size() + 1 + ". To Exit and Back to Main Menu");

                    System.out.print("Please choose one of them and we will recommend you with similar movies: ");
                    int movieOption = in.nextInt();

                    if (movieOption == store.getMovieList().size() + 1) {
                        System.out.println("You decided to exit the current menu");
                        continue;
                    }

                    if (movieOption < 1 || movieOption > store.getMovieList().size()) {
                        System.out.println("Please enter a movie option from 1 to " + store.getMovieList().size());
                        continue;
                    }

                    Movie movie = store.getMovieList().get(movieOption - 1);
                    List<Movie> similarMovies = movie.recommendedSimilarMovies(store.getMovieList());

                    System.out.println("Similar movies:");
                    for (Movie similarMovie : similarMovies) {
                        System.out.println(similarMovie);
                    }
                } else if (option == 5) {
                    for (int i = 0; i < store.getMusicList().size(); i++) {
                        Music music = store.getMusicList().get(i);
                        System.out.println(i + 1 + ". " + music);
                    }

                    System.out.println(store.getMusicList().size() + 1 + ". To Exit and Back to Main Menu");

                    System.out.print("Please choose one of them and we will generate a playlist: ");
                    int musicOption = in.nextInt();

                    if (musicOption == store.getMusicList().size() + 1) {
                        System.out.println("You decided to exit the current menu");
                        continue;
                    }

                    if (musicOption < 1 || musicOption > store.getMusicList().size()) {
                        System.out.println("Please enter a music option from 1 to " + store.getMusicList().size());
                        continue;
                    }

                    Music music = store.getMusicList().get(musicOption - 1);
                    List<Music> playlist = music.generatePlaylist(store.getMusicList());

                    System.out.println("Playlist:");
                    for (Music playlistMusic : playlist) {
                        System.out.println(playlistMusic);
                    }
                } else if (option == 6) {
                    store.displayUsers();
                } else if (option == 7) {
                    System.out.print("Please enter book title: ");
                    in.nextLine();
                    String title = in.nextLine();

                    Book book = store.searchBook(title);
                    if (book != null) {
                        System.out.println("Found the book: " + book);
                    } else {
                        System.out.println("Book not found");
                    }
                } else if (option == 8) {
                    user.checkout();
                } else {
                    break;  // else the option would be 9, so we exit from the loop
                }
            } catch (InputMismatchException e) {
                in.nextLine();
                System.out.println("Please enter an integer");
            }
        }
    }
}