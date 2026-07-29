abstract class Person {

    private String name;
    private int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }


    public String getName() {
        return name;
    }


    public int getId() {
        return id;
    }


    abstract void performRole();

    abstract void displayDetails();
}


// Student inherits Person
class Student extends Person {

    Student(String name, int id) {
        super(name, id);
    }


    void performRole() {
        System.out.println("Student can borrow books");
    }


    void displayDetails() {
        System.out.println("Student Name: " + getName());
        System.out.println("Student ID: " + getId());
    }
}


// Librarian inherits Person
class Librarian extends Person {

    Librarian(String name, int id) {
        super(name, id);
    }


    void performRole() {
        System.out.println("Librarian manages books");
    }


    void displayDetails() {
        System.out.println("Librarian Name: " + getName());
        System.out.println("Librarian ID: " + getId());
    }
}


// Book class with Encapsulation
class Book {

    private int bookId;
    private String title;
    private boolean issued;


    Book(int id, String title) {
        bookId = id;
        this.title = title;
        issued = false;
    }


    public String getTitle() {
        return title;
    }


    public boolean isIssued() {
        return issued;
    }


    public void issueBook() {
        issued = true;
    }


    public void returnBook() {
        issued = false;
    }
}


// Library class
class Library {

    Book[] books = new Book[10];
    int count = 0;


    void addBook(Book b) {

        books[count] = b;
        count++;

        System.out.println("Book Added");
    }


    void issueBook(String title) {

        for(int i=0;i<count;i++) {

            if(books[i].getTitle().equals(title)
                    && !books[i].isIssued()) {

                books[i].issueBook();

                System.out.println("Book Issued");
                return;
            }
        }

        System.out.println("Book Not Available");
    }


    void returnBook(String title) {

        for(int i=0;i<count;i++) {

            if(books[i].getTitle().equals(title)) {

                books[i].returnBook();

                System.out.println("Book Returned");
                return;
            }
        }
    }


    void searchBook(String title) {

        for(int i=0;i<count;i++) {

            if(books[i].getTitle().equals(title)) {

                System.out.println("Book Found: " + title);
                return;
            }
        }

        System.out.println("Book Not Found");
    }


    void displayAvailableBooks() {

        System.out.println("Available Books:");

        for(int i=0;i<count;i++) {

            if(!books[i].isIssued()) {

                System.out.println(books[i].getTitle());
            }
        }
    }
}


public class task10 {

    public static void main(String[] args) {

        Student s = new Student("Rahul",101);
        Librarian l = new Librarian("John",1);

        s.displayDetails();
        s.performRole();

        l.displayDetails();
        l.performRole();


        Library library = new Library();


        Book b1 = new Book(1,"Java Programming");
        Book b2 = new Book(2,"OOP Concepts");


        library.addBook(b1);
        library.addBook(b2);


        library.displayAvailableBooks();


        library.issueBook("Java Programming");


        library.displayAvailableBooks();


        library.returnBook("Java Programming");


        library.searchBook("OOP Concepts");
    }
}