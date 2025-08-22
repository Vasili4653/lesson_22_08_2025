import java.util.LinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Лямбда выражения
        SmartList<Book> books = new SmartList<>();
        books.filter((Book book) -> book.authors.size() > 3);
        // замена анонимных объектов
        //Альтернативный вариант
        /*books.filter((Book book) -> {// Book можно убрать
            return book.authors.size() > 3;
        });// замена анонимных объектов(с одним непереопределенным методом)*/
        books.sort((a, b) -> a.getPageCounter() - b.getPageCounter());// сортировка по возрастанию
        books.<BookCard>map((book) -> new BookCard(
                book.getName(),
                book.getIsbn(),
                book.authors.size()));
        SmartList<BookCard> cards = books
                .filter((b) -> b.getPageCounter() > 4)
                .sort((a, b) -> a.authors.size() - b.authors.size())
                .map((b) -> new BookCard(...));
        LinkedList<String> list = new LinkedList<>();
        list.stream().filter().map().sorted();

    }
}