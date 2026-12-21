
import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private int id;
    private String title;
    private boolean available = true;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean status) {
        available = status;
    }
}

abstract class User {
    String name;

    User(String name) {
        this.name = name;
    }

    abstract void displayRole();
}

class Student extends User {
    Student(String name) {
        super(name);
    }

    void displayRole() {
        System.out.println("Student: " + name);
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
        System.out.println("Book added successfully!");
    }

    void borrowBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (b.isAvailable()) {
                    b.setAvailable(false);
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book already borrowed!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (!b.isAvailable()) {
                    b.setAvailable(true);
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not borrowed!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    void displayBooks() {
        System.out.println("\nLibrary Books:");
        for (Book b : books) {
            System.out.println(b.getId() + " - "
                + b.getTitle() + " - "
                + (b.isAvailable() ? "Available" : "Borrowed"));
        }
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        User user = new Student("Sarika");
        user.displayRole();

        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    library.addBook(new Book(id, title));
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    library.borrowBook(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 4:
                    library.displayBooks();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
