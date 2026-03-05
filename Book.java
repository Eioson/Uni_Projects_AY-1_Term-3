import java.util.ArrayList;
import java.util.Scanner;

public class Book{
    // private attr: title (String), author (String), yrPublished (int)
    // Methods: constructor, getters/Setters, displayInfo()
    // Subclasses: Printed Book, EBook (Both inherit from Book)
    // Printed Book: additional attr: numPages (int), coverType (String)
    // EBook: additional attr: fileSize (double), format (String)

    // Place books into a ArrayList<Book> and demonstrate polymorphism by calling displayInfo() on each book in the list.
    // Print all books in the list, showing their specific details based on their type (PrintedBook or EBook).

    // Goal: Properly implement inheritance and encapsulation with polymorphism

    private String title;
    private String author;
    private int yrPublished;

    public Book(String title, String author, int yrPublished) {
        this.title = title;
        this.author = author;
        this.yrPublished = yrPublished;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYrPublished() {
        return yrPublished;
    }

    public void setYrPublished(int yrPublished) {
        this.yrPublished = yrPublished;
    }

    public void displayInfo() {
        System.out.println("\n--- Book Information ---");
        System.out.println("  Title: " + title);
        System.out.println("  Author: " + author);
        System.out.println("  Year Published: " + yrPublished);
    }

    // ---- Main method to demonstrate functionality ----

    public static void main(String[] args) {
    ArrayList<Book> books = new ArrayList<>();
    try(Scanner scanner = new Scanner(System.in)) {

    while (true) {

        // -- Get intiial book info from user input --
        System.out.println("Enter book information: ");
        System.out.print("  Title: ");
        String title = scanner.nextLine();
        System.out.print("  Author: ");
        String author = scanner.nextLine();
        System.out.print("  Year Published: ");
        int yrPublished = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        // -- Handles book type --
        System.out.print("\nIs this a Printed Book or an EBook? (Enter 'Printed' or 'EBook')"
        + "\n\t>  ");
        String bookType = scanner.nextLine();
        if (!bookType.equalsIgnoreCase("Printed") && !bookType.equalsIgnoreCase("EBook")) {
            System.out.print("!!!  Invalid input. Please enter 'Printed' or 'EBook': ");
            bookType = scanner.nextLine();
        }

        if (bookType.equalsIgnoreCase("Printed")) {
            System.out.print("  Number of Pages: ");
            int numPages = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character
            System.out.print("  Cover Type (Soft or Hard): ");
            String coverType = scanner.nextLine();
            if (!coverType.equalsIgnoreCase("Soft") && !coverType.equalsIgnoreCase("Hard")) {
                System.out.print("!!!  Invalid input. Please enter 'Soft' or 'Hard': ");
                coverType = scanner.nextLine();
            }
            
            books.add(new PrintedBook(title, author, yrPublished, numPages, coverType));
        } 
         
        else if (bookType.equalsIgnoreCase("EBook")) {
            System.out.print("  File Size (in MB): ");
            double fileSize = scanner.nextDouble();
            scanner.nextLine(); // Consume the newline character
            System.out.print("  Format (e.g., PDF, EPUB): ");
            String format = scanner.nextLine();
            books.add(new EBook(title, author, yrPublished, fileSize, format));
        }

        System.out.print("\nDo you want to add another book? (yes/no)"
        + "\n  >  ");
        String choice = scanner.nextLine();
        if (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no")) {
            System.out.print("!!!  Invalid input. Please enter 'yes' or 'no': ");
            choice = scanner.nextLine();
        }

        if (!choice.equalsIgnoreCase("yes")) {
            break;
            }
        else {
            System.out.println("\n");
            }
        }     
    }
    

    for (Book book : books) {
        book.displayInfo();
        System.out.println();
        }
    }

}

class PrintedBook extends Book {
    private int numPages;
    private String coverType;

    public PrintedBook(String title, String author, int yrPublished, int numPages, String coverType) {
        super(title, author, yrPublished);
        this.numPages = numPages;
        this.coverType = coverType;
    }

    public int getNumPages() {
        return numPages;
    }

    public void setNumPages(int numPages) {
        this.numPages = numPages;
    }

    public String getCoverType() {
        return coverType;
    }

    public void setCoverType(String coverType) {
        this.coverType = coverType;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Number of Pages: " + numPages);
        System.out.println("  Cover Type: " + coverType);
    }
}

class EBook extends Book {
    private double fileSize;
    private String format;

    public EBook(String title, String author, int yrPublished, double fileSize, String format) {
        super(title, author, yrPublished);
        this.fileSize = fileSize;
        this.format = format;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  File Size: " + fileSize + " MB");
        System.out.println("  Format: " + format);
    }
}