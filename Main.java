import java.util.ArrayList;
import java.util.Scanner;

// Base classes and Book are the same as yours
class person {
    int id;
    String name;
    person(int id,String name){ this.id=id; this.name=name; }
    void display_info(){ System.out.println("id: "+id+"\nname: "+name); }
}

class Student extends person {
    String grade;
    Student(int id, String name,String grade){ super(id,name); this.grade=grade; }
}

class librarian extends person {
    String employeeNumber;
    librarian(int id,String name ,String e){ super(id,name); this.employeeNumber=e; }
}

class Book {
    int bookId;
    String title;
    String author;
    boolean isavailable;

    Book(int bookId,String title,String author){
        this.bookId=bookId;
        this.title=title;
        this.author=author;
        this.isavailable=true;
    }

    void displaybookinfo(){
        System.out.println("bookId: "+bookId);
        System.out.println("title: "+title);
        System.out.println("author: "+author);
        System.out.println("available: "+isavailable);
        System.out.println("-------------------");
    }
}

// Library class
class library {
    ArrayList<Book> books = new ArrayList<>();
    void addBook(Book book){
        books.add(book);
        System.out.println("Book added: " + book.title);
    }

    void displayBooks() {
        if(books.isEmpty()){ System.out.println("No books in library."); return; }
        for(Book b: books) b.displaybookinfo();
    }

    Book searchBook(String title){
        for(Book b: books){
            if(b.title.equalsIgnoreCase(title)) return b;
        }
        return null;
    }
}

// Borrowable interface
interface Borrowable {
    void borrow(Book book);
    void returnItem(Book book);
}

// Library user
class library_user implements Borrowable {
    String name;
    ArrayList<Book> borrowedBooks = new ArrayList<>();
    final int MAX_BORROW = 3;

    library_user(String name){ this.name=name; }

    public void borrow(Book book){
        if(borrowedBooks.size()>=MAX_BORROW){
            System.out.println(name+" cannot borrow more than "+MAX_BORROW+" books");
            return;
        }
        if(!book.isavailable){
            System.out.println("Book '" + book.title + "' is already borrowed");
            return;
        }
        borrowedBooks.add(book);
        book.isavailable=false;
        System.out.println(name + " borrowed: " + book.title);
    }

    public void returnItem(Book book){
        if(borrowedBooks.contains(book)){
            borrowedBooks.remove(book);
            book.isavailable=true;
            System.out.println(name + " returned: " + book.title);
        } else {
            System.out.println(name + " did not borrow this book.");
        }
    }
}

// Main program
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        library lib = new library();
        library_user user = new library_user("Mai"); 

        while(true){
            System.out.println("\nLibrary Menu");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice){
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    Book newBook = new Book(id, title, author);
                    lib.addBook(newBook);
                    break;

                case 2:
                    lib.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book Title to borrow: ");
                    String borrowTitle = sc.nextLine();
                    Book bookToBorrow = lib.searchBook(borrowTitle);
                    if(bookToBorrow != null) user.borrow(bookToBorrow);
                    else System.out.println("Book not found!");
                    break;

                case 4:
                    System.out.print("Enter Book Title to return: ");
                    String returnTitle = sc.nextLine();
                    Book bookToReturn = lib.searchBook(returnTitle);
                    if(bookToReturn != null) user.returnItem(bookToReturn);
                    else System.out.println("Book not found!");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
