package Book;

public class Main {

    public static void main(String[] args) {

        Book[] books = {
                new Book("Java Basics", 250),
                new Book("OOP Guide", 300),
                new Book("Clean Code", -10)
        };



        books[0].borrowBook(3);
        books[1].borrowBook(0);
        books[1].returnBook();
        books[2].borrowBook();
        books[2].setPages(-5);

        int totalPages = 0;
        for (Book b : books) {
            b.printInfo();
            totalPages += b.getPages();
        }

        System.out.println("Total Pages: " + totalPages);
    }
}