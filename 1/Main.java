import java.io.File;
import java.io.PrintStream;

class Book {
    String name;
    String author;
    float price;
    int edition;

    Book(String name, String author, float price, int edition) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.edition = edition;
    }

    void print() {
        System.out.printf("%25s %20s %8.2f %3d%n", name, author, price, edition);
    }

    void printToFile(PrintStream stream) {
        stream.printf("%25s %20s %8.2f %3d%n", name, author, price, edition);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Book[] books = {
            new Book("Отец Сергий", "Лев Толстой", 500, 3),
            new Book("Детство", "Максим Горький", 700, 4),
            new Book("В людях", "Максим Горький", 300, 1),
            new Book("Код да Винчи", "Дэн Браун", 550, 2),
            new Book("Вишнёвый сад", "Антон Чехов", 200, 1),
            new Book("Преступление и наказание", "Фёдор Достоевский", 640, 5),
            new Book("Мастер и Маргарита", "Михаил Булгаков", 720, 6),
            new Book("Война и мир", "Лев Толстой", 1200, 8),
            new Book("Евгений Онегин", "Александр Пушкин", 380, 4),
            new Book("Мёртвые души", "Николай Гоголь", 410, 3),
            new Book("Герой нашего времени", "Михаил Лермонтов", 340, 2),
            new Book("Отцы и дети", "Иван Тургенев", 460, 5)
        };

        for (int i = 0; i < books.length; i++) {
            int max = i;
            for (int j = i + 1; j < books.length; j++) {
                if (books[max].price < books[j].price) max = j;
            }
            Book t = books[i]; books[i] = books[max]; books[max] = t;
        }
        System.out.println("--- По цене ---");
        for (Book b : books) b.print();

        for (int i = 0; i < books.length; i++) {
            int min = i;
            for (int j = i + 1; j < books.length; j++) {
                if (books[min].edition > books[j].edition) min = j;
            }
            Book t = books[i]; books[i] = books[min]; books[min] = t;
        }
        System.out.println("--- По изданию ---");
        for (Book b : books) b.print();

        for (int i = 0; i < books.length; i++) {
            int min = i;
            for (int j = i + 1; j < books.length; j++) {
                if (books[min].name.compareTo(books[j].name) > 0) min = j;
            }
            Book t = books[i]; books[i] = books[min]; books[min] = t;
        }
        System.out.println("--- По названию ---");
        for (Book b : books) b.print();

        PrintStream out = new PrintStream(new File("data.txt"), "UTF-8");
        for (Book b : books) b.printToFile(out);
        out.close();
    }
}
