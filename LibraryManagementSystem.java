import java.util.*;
class Library{
        
    private List<Book> books;
    private List<User> users;

    public Library() {
        books=new ArrayList<>();
        users=new ArrayList<>();
    }
    public void addBook(Book book){
        books.add(book);
    }
    public void registerUser(User user){
        users.add(user);
    }
    public void issueBook(String bookTitle, String userName){
        Book book =findBook(bookTitle);
        User user=findUser(userName);

        if(book == null) {
            System.out.println("book not found");
            return;
        }

        if(user == null) {
            System.out.println("user not found");
            return;
        }

        if(book.isIssued()) {
            System.out.println("book is already issued");
        }
        else {
            book.issue();
            user.borrowBook(book);
            System.out.println("book \""+bookTitle+"\" issued to "+userName);
        }   
    }
        public void returnBook(String bookTitle, String userName){
        Book book =findBook(bookTitle);
        User user=findUser(userName);

        if(book == null) {
           System.out.println("book not found");
           return;
        }

        if(user == null) {
            System.out.println("user not found");
            return;
        }

        if(user.returnBook(book)) {
            book.returnbook();
            System.out.println("book \""+bookTitle+"\" returned by "+userName);
        }
        else {
            System.out.println("book \""+bookTitle+"\" did not borrowed by "+userName);
        }   
    }
    private Book findBook(String title) {
        for(Book b : books) {
            if(b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }
    
        private User findUser(String name) {
        for(User u : users) {
            if(u.getName().equalsIgnoreCase(name)) {
                return u;
            }
        }
        return null;
    }
    public void showAvailableBooks() {
        System.out.println("available books");
        for(Book book : books){
            if(!book.isIssued()) {
                System.out.println(book);
            }
        }
    }
}


class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title=title;
        this.author=author;
        this.isIssued=false;
    }

    public void issue(){
        this.isIssued=true;
    }

    public void returnbook(){
        this.isIssued=false;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title+"  "+author+"  "+(isIssued? "issued":"available");
    }
}

class User {
    private String name;
    private List<Book> borrowedBooks;

    public User(String name){
        this.name=name;
        borrowedBooks=new ArrayList<>();
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public boolean returnBook(Book book) {
        return borrowedBooks.remove(book);
    }

    public List<Book> getborrowedbooks() {
        return borrowedBooks;
    }

    public String getName() {
        return name;
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books
        library.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald"));
        library.addBook(new Book("1984", "George Orwell"));
        library.addBook(new Book("To Kill a Mockingbird", "Harper Lee"));

        // Register users
        library.registerUser(new User("alice"));
        library.registerUser(new User("Bob"));

        // Operations
        library.showAvailableBooks();

        library.issueBook("1984", "Alice");
        library.issueBook("1984", "Bob");

        library.showAvailableBooks();

        library.returnBook("1984", "Alice");
        library.returnBook("1984", "Bob");

        library.showAvailableBooks();
    }
}