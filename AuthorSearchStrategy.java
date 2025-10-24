public class AuthorSearchStrategy implements SearchStrategy {
    @Override
    public void search(String query) {
        System.out.println("Searching for books by author: " + query);
    }
}
