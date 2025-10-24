public class CategorySearchStrategy implements SearchStrategy {
    @Override
    public void search(String query) {
        System.out.println("Searching for books in category: " + query);
    }
}
