public class LibraryContext {
    private SearchStrategy searchStrategy;

    public void setSearchStrategy(SearchStrategy searchStrategy) {
        this.searchStrategy = searchStrategy;
    }

    public void performSearch(String query) {
        searchStrategy.search(query);
    }
}
