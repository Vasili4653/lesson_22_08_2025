public class BookCard {
    public String isbn;
    public String name;
    public int authorsCount;

    public String toString(){
        return String.format("%s, authors count: %d, ISBN: %s", name, authorsCount, isbn);
    }

    BookCard(String name, String isbn, int authorsCount){
        this.name = name;
        this.isbn = isbn;
        this.authorsCount = authorsCount;

    }
}
