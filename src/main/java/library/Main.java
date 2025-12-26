import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Создаем библиотеку
        Library library = new Library();

        // Добавление книг
        System.out.println("=== ДОБАВЛЕНИЕ КНИГ ===");
        library.addBook(new Book(1, "Война и мир",
                "Л.Н. Толстой", 1869, "978-5-17-090335-2"));
        library.addBook(new Book(2, "Преступление и наказание",
                "Ф.М. Достоевский", 1866, "978-5-17-090336-9"));
        library.addBook(new Book(3, "Анна Каренина",
                "Л.Н. Толстой", 1877, "978-5-17-090337-6"));
        library.addBook(new Book(4, "Идиот",
                "Ф.М. Достоевский", 1869, "978-5-17-090338-3"));

        System.out.println("\n=== ПОИСК КНИГ ПО АВТОРУ ===");
        List<Book> tolstoibooks = library.findBooksByAuthor("Л.Н. Толстой");
        System.out.println("Книги Толстого:");
        for (Book book : tolstoibooks) {
            System.out.println(book);
        }

        System.out.println("\n=== ДОСТУПНЫЕ КНИГИ ===");
        List<Book> availableBooks = library.getAvailableBooks();
        for (Book book : availableBooks) {
            System.out.println(book);
        }

        library.printOperationLog();

    }
}