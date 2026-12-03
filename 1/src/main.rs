use std::fs::File;
use std::io::Write;

struct Book {
    name: String,
    author: String,
    price: f64,
    year: i32,
    pages: i32,
    stock: bool,
}

impl Book {
    fn new(name: &str, author: &str, price: f64, year: i32, pages: i32, stock: bool) -> Self {
        Self {
            name: name.to_string(),
            author: author.to_string(),
            price,
            year,
            pages,
            stock,
        }
    }
    fn line(&self) -> String {
        let ok = if self.stock { "да" } else { "нет" };
        format!(
            "{:<24} | {:<18} | {:>7.2} | {:>4} | {:>4} стр. | в наличии: {}",
            self.name, self.author, self.price, self.year, self.pages, ok
        )
    }
    fn print(&self) {
        println!("{}", self.line());
    }
}
fn show(title: &str, books: &Vec<Book>) {
    println!("\n=== {} ===", title);
    for b in books {
        b.print();
    }
}

fn save(path: &str, books: &Vec<Book>) {
    let mut file = File::create(path).expect("error");
    for b in books {
        writeln!(file, "{}", b.line()).expect("error");
    }
}

fn main() {
    // Массив (вектор) из 12 объектов с полями разных типов
    let mut books = vec![
        Book::new("Отец Сергий", "Лев Толстой", 500.0, 1898, 96, true),
        Book::new("Детство", "Максим Горький", 700.0, 1913, 240, true),
        Book::new("В людях", "Максим Горький", 300.0, 1916, 352, false),
        Book::new("Код да Винчи", "Дэн Браун", 550.5, 2003, 480, true),
        Book::new("Вишнёвый сад", "Антон Чехов", 200.0, 1904, 128, true),
        Book::new("Преступление и наказание", "Фёдор Достоевский", 640.0, 1866, 672, true),
        Book::new("Мастер и Маргарита", "Михаил Булгаков", 720.0, 1967, 480, true),
        Book::new("Война и мир", "Лев Толстой", 1200.0, 1869, 1300, false),
        Book::new("Евгений Онегин", "Александр Пушкин", 380.0, 1833, 224, true),
        Book::new("Мёртвые души", "Николай Гоголь", 410.5, 1842, 352, true),
        Book::new("Герой нашего времени", "Михаил Лермонтов", 340.0, 1840, 256, false),
        Book::new("Отцы и дети", "Иван Тургенев", 460.0, 1862, 288, true),
    ];

    show("Исходный список", &books);

    // Сортировка по цене (от дорогих к дешёвым)
    books.sort_by(|a, b| b.price.total_cmp(&a.price));
    show("Сортировка по цене (убывание)", &books);

    // Сортировка по году издания (от старых к новым)
    books.sort_by_key(|b| b.year);
    show("Сортировка по году (возрастание)", &books);

    // Сортировка по названию (по алфавиту)
    books.sort_by(|a, b| a.name.cmp(&b.name));
    show("Сортировка по названию", &books);

    // Сортировка по количеству страниц (возрастание)
    books.sort_by_key(|b| b.pages);
    show("Сортировка по страницам", &books);

    // Выгрузка в файл
    save("books.txt", &books);
}
