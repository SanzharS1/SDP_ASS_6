public class LibraryFacade {
    private LibraryContext libraryContext;

    public LibraryFacade() {
        libraryContext = new LibraryContext();
    }

    public void searchByTitle(String title) {
        libraryContext.setSearchStrategy(new TitleSearchStrategy());
        libraryContext.performSearch(title);
    }

    public void searchByAuthor(String author) {
        libraryContext.setSearchStrategy(new AuthorSearchStrategy());
        libraryContext.performSearch(author);
    }

    public void searchByCategory(String category) {
        libraryContext.setSearchStrategy(new CategorySearchStrategy());
        libraryContext.performSearch(category);
    }
}
