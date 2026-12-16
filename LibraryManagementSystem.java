import java.util.*;
import java.time.LocalDate;
class Book {
    private String bookID, title, author;
    private int count;
    public Book(String bookID, String title, String author, int count) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.count = count;
    }
    public String getBookID() { return bookID; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getCount() { return count; }
    public void increaseCount() { count++; }
    public void decreaseCount() { if (count > 0) count--; }
    public boolean isAvailable() { return count > 0; }
    public String toString() {
        String status = (count > 0) ? "Available" : "Not Available";
        return String.format("%-6s %-25s %-18s %-7d %s", bookID, title, author, count, status);
    }
}

class Student {
    private String studentID, name;
    public Student(String studentID, String name) {
        this.studentID = studentID;
        this.name = name;
    }
    public String getStudentID() { return studentID; }
    public String getName() { return name; }
    public String toString() {
        return String.format("%-6s %-20s", studentID, name);
    }
}

class BorrowRecord {
    private String studentID, bookID;
    private LocalDate issueDate, returnDate;
    public BorrowRecord(String studentID, String bookID, LocalDate issueDate, LocalDate returnDate) {
        this.studentID = studentID;
        this.bookID = bookID;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }
    public String getStudentID() { return studentID; }
    public String getBookID() { return bookID; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String toString() {
        return String.format("Student: %-5s | Book: %-5s | Issue: %-10s | Return: %-10s",
                studentID, bookID, issueDate, returnDate);
    }
}
public class LibraryManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList<>();
    static HashMap<String, Student> students = new HashMap<>();
    static ArrayList<BorrowRecord> borrowList = new ArrayList<>();
    public static void main(String[] args) {
        addSampleData();
        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Add Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Borrowed Records");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 : addBook();break;
                case 2 : displayBooks();break;
                case 3 : addStudent();break;
                case 4 : displayStudents();break;
                case 5 : borrowBook();break;
                case 6 : returnBook();break;
                case 7 : viewBorrowedRecords();break;
                case 8 : {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default : System.out.println("Invalid choice! Try again.");
            }
        }
    }
    private static void addSampleData() {
        books.add(new Book("B001", "Java Programming", "James Gosling", 20));
        books.add(new Book("B002", "Python Basics", "Guido van Rossum", 6));
        books.add(new Book("B003", "C Programming", "Dennis Ritchie", 10));

        students.put("S001", new Student("S001", "Abinaya"));
        students.put("S002", new Student("S002", "Ananthi"));
        students.put("S003", new Student("S003", "Karthik"));
    }
    private static void addBook() {
        System.out.print("Enter Book ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        System.out.print("Enter Number of Copies: ");
        int count = Integer.parseInt(sc.nextLine());
        books.add(new Book(id, title, author, count));
        System.out.println("Book added successfully!");
    }
    private static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }
        System.out.println("\n--- Book List ---");
        System.out.printf("%-6s %-25s %-18s %-7s %s%n", "ID", "Title", "Author", "Count", "Status");
        System.out.println("-------------------------------------------------------------------");
        for (Book b : books) {
            System.out.println(b);
        }
    }
    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();
        if (students.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        students.put(id, new Student(id, name));
        System.out.println("Student added successfully!");
    }
    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }
        System.out.println("\n--- Student List ---");
        System.out.printf("%-6s %-20s%n", "ID", "Name");
        System.out.println("----------------------------");
        for (Student s : students.values()) {
            System.out.println(s);
        }
    }
    private static void borrowBook() {
        System.out.print("Enter Student ID: ");
        String sid = sc.nextLine();
        if (!students.containsKey(sid)) {
            System.out.println("Student not found!");
            return;
        }
        System.out.print("Enter Book ID to borrow: ");
        String bid = sc.nextLine();
        for (Book b : books) {
            if (b.getBookID().equalsIgnoreCase(bid)) {
                if (!b.isAvailable()) {
                    System.out.println("Book not available (All copies borrowed).");
                    return;
                }
                LocalDate issueDate = LocalDate.now();
                LocalDate returnDate = issueDate.plusDays(14);
                b.decreaseCount(); // decrease available copies
                borrowList.add(new BorrowRecord(sid, bid, issueDate, returnDate));
                System.out.println("Book borrowed successfully!");
                System.out.println("Issue Date: " + issueDate);
                System.out.println("Return Date: " + returnDate + " (Future)");
                System.out.println("Book count updated: " + b.getCount() + " copies left.");
                return;
            }
        }
        System.out.println("Book ID not found!");
    }
    private static void returnBook() {
        System.out.print("Enter Student ID: ");
        String sid = sc.nextLine();
        System.out.print("Enter Book ID to return: ");
        String bid = sc.nextLine();
        Iterator<BorrowRecord> itr = borrowList.iterator();
        while (itr.hasNext()) {
            BorrowRecord br = itr.next();
            if(br.getStudentID().equalsIgnoreCase(sid)&&br.getBookID().equalsIgnoreCase(bid)) {
                for (Book b : books) {
                    if (b.getBookID().equalsIgnoreCase(bid)) {
                        b.increaseCount();
                        break;
                    }
                }
                itr.remove();
                System.out.println("Book returned successfully!");
                System.out.println("Book count updated after return.");
                return;
            }
        }
        System.out.println("No matching borrowed record found!");
    }
    private static void viewBorrowedRecords() {
        if (borrowList.isEmpty()) {
            System.out.println("No borrowed records yet.");
            return;
        }
        System.out.println("\n--- Borrowed Records ---");
        for (BorrowRecord r : borrowList) {
            System.out.println(r);
        }
    }
}
