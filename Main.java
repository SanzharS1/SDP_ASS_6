public class Main {
    public static void main(String[] args) {
        LibraryFacade libraryFacade = new LibraryFacade();

        libraryFacade.searchByTitle("The Great Gatsby");
        libraryFacade.searchByAuthor("F. Scott Fitzgerald");
        libraryFacade.searchByCategory("Fiction");
    }
}
