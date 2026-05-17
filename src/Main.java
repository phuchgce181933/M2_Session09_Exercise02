//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Tạo 3 object Book
        Book b1 = new Book("Java", "James", 100.0);
        Book b2 = new Book("Python", "Guido", 120.0);
        Book b3 = new Book("C++", "Bjarne", 150.0);

        // Tạo mảng lưu danh sách sách
        Book[] books = {b1, b2, b3};

        // In danh sách sách
        System.out.println("LIST OF BOOKS\n");

        for (Book book : books) {
            book.printInfo();
        }
    }
}