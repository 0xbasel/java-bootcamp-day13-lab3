import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<User> users;
    private List<Media> mediaList;

    public Store() {

    }

    public Store(List<User> users, List<Media> mediaList) {
        this.users = users;
        this.mediaList = mediaList;
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Media> getMediaList() {
        return mediaList;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public void setMediaList(List<Media> mediaList) {
        this.mediaList = mediaList;
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("Added user " + user.getUsername() + " to the list");
    }

    public void displayUsers() {
        System.out.println("==============================");
        System.out.println("Registered users:");
        for (User user : users) {
            System.out.println(user);
        }
        System.out.println("==============================");
    }

    public void addMedia(Media media) {
        mediaList.add(media);
        System.out.println("Added media " + media.getTitle() + " to the list");
    }

    public void displayMedias() {
        System.out.println("Available medias:");
        for (int i = 0; i < mediaList.size(); i++) {
            Media media = mediaList.get(i);
            if (media instanceof Book book) {
                System.out.println(i + 1 + ". " + book + ", average rating: " + book.getAverageRating());
            } else {
                System.out.println(i + 1 + ". " + media);
            }
        }
    }

    public Book searchBook(String title) {
        for (Media media : mediaList) {
            if (media instanceof Book book) {    // we only check for books
                if (book.getTitle().equalsIgnoreCase(title)) {
                    return book;
                }
            }
        }
        return null;    // not found
    }

    public List<Book> getBookList() {
        List<Book> bookList = new ArrayList<>();
        for (Media m : mediaList) {
            if (m instanceof Book book) {
                bookList.add(book);
            }
        }
        return bookList;
    }

    public List<Music> getMusicList() {
        List<Music> musicList = new ArrayList<>();
        for (Media m : mediaList) {
            if (m instanceof Music music) {
                musicList.add(music);
            }
        }
        return musicList;
    }

    public List<Movie> getMovieList() {
        List<Movie> movieList = new ArrayList<>();
        for (Media m : mediaList) {
            if (m instanceof Movie movie) {
                movieList.add(movie);
            }
        }
        return movieList;
    }

    @Override
    public String toString() {
        return "users=" + users + ", mediaList=" + mediaList;
    }
}
