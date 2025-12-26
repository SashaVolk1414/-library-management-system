import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private OperationLog operationLog;

    public Library() {
        this.books = new ArrayList<>();
        this.operationLog = new OperationLog();
    }

    // Вложенный статический класс для журнала операций
    public static class OperationLog {
        // Внутренний класс для записи операции
        public class LogEntry {
            private OperationType type;
            private LocalDateTime timestamp;
            private String description;

            public LogEntry(OperationType type, String description) {
                this.type = type;
                this.description = description;
                this.timestamp = LocalDateTime.now();
            }

            public OperationType getType() {
                return type;
            }

            public LocalDateTime getTimestamp() {
                return timestamp;
            }

            public String getDescription() {
                return description;
            }

            @Override
            public String toString() {
                return String.format("[%s] %s - %s",
                        timestamp, type, description);
            }
        }

        // Enum для типов операций
        public enum OperationType {
            ADD_BOOK("Добавление книги"),
            BORROW("Выдача книги"),
            RETURN("Возврат книги");

            private final String description;

            OperationType(String description) {
                this.description = description;
            }

            @Override
            public String toString() {
                return description;
            }
        }

        private List<LogEntry> entries;

        public OperationLog() {
            this.entries = new ArrayList<>();
        }

        public void addEntry(OperationType type, String description) {
            entries.add(new LogEntry(type, description));
        }

        public List<LogEntry> getEntries() {
            return new ArrayList<>(entries);
        }

        public void printLog() {
            if (entries.isEmpty()) {
                System.out.println("Журнал операций пуст");
                return;
            }

            System.out.println("\n=== ЖУРНАЛ ОПЕРАЦИЙ ===");
            for (int i = 0; i < entries.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, entries.get(i));
            }
        }
    }

    // Методы библиотеки

    public void addBook(Book book) {
        books.add(book);
        operationLog.addEntry(OperationLog.OperationType.ADD_BOOK,
                "Добавлена книга: " + book.getTitle());
        System.out.println("Книга добавлена: " + book.getTitle());
    }

    public Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<Book> findBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        return result;
    }

    public boolean borrowBook(int id) {
        Book book = findBookById(id);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            operationLog.addEntry(OperationLog.OperationType.BORROW,
                    "Выдана книга: " + book.getTitle() + " (ID: " + id + ")");
            System.out.println("Книга выдана: " + book.getTitle());
            return true;
        }
        System.out.println("Книга с ID " + id + " не найдена или уже выдана");
        return false;
    }

    public boolean returnBook(int id) {
        Book book = findBookById(id);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            operationLog.addEntry(OperationLog.OperationType.RETURN,
            "Возвращена книга: " + book.getTitle() + " (ID: " + id + ")");
            System.out.println("Книга возвращена: " + book.getTitle());
            return true;
        }
        System.out.println("Книга с ID " + id + " не найдена или уже в библиотеке");
        return false;
    }

    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                result.add(book);
            }
        }
        return result;
    }

    public void printOperationLog() {
        operationLog.printLog();
    }

    // Дополнительный метод для демонстрации (для cherry-pick)
    public String getStatistics() {
        int total = books.size();
        int available = getAvailableBooks().size();
        int borrowed = total - available;

        return String.format("Статистика библиотеки:\n" +
                        "Всего книг: %d\n" +
                        "Доступно: %d\n" +
                        "Выдано: %d",
                total, available, borrowed);
    }

    // Методы для демонстрации experimental ветки
    public boolean removeBook(int id) {
        Book book = findBookById(id);
        if (book != null) {
            books.remove(book);
            System.out.println("Книга удалена: " + book.getTitle());
            return true;
        }
        return false;
    }

    public boolean updateBook(int id, Book newData) {
        Book book = findBookById(id);
        if (book != null) {
            // В реальном приложении здесь была бы логика обновления полей
            System.out.println("Книга обновлена: ID " + id);
            return true;
        }
        return false;
    }
}