import java.util.ArrayList;
import java.util.Scanner;

public class LibraryDemoLoera {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        
        System.out.println("Welcome to the ABC Library System:");
        
        String continueInput = "yes";
        while (continueInput.equalsIgnoreCase("yes")) {
            System.out.println("To insert a book, enter its details:");
            
            // Get book title
            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine();
            while (title.trim().isEmpty()) {
                System.out.print("Enter Book Title: ");
                title = scanner.nextLine();
            }
            
            // Get book price
            System.out.print("Enter Book Price: ");
            double price = scanner.nextDouble();
            while (price <= 0) {
                System.out.print("Enter Book Price: ");
                price = scanner.nextDouble();
            }
            
            // Get number of copies
            System.out.print("Enter number of copies[min 1 and max 50]: ");
            int numberOfCopies = scanner.nextInt();
            while (numberOfCopies < 1 || numberOfCopies > 50) {
                System.out.println("The number of copies cannot be less than 1 or greater than 50");
                System.out.print("Enter number of copies[min 1 and max 50]: ");
                numberOfCopies = scanner.nextInt();
            }
            
            scanner.nextLine(); // consume newline
            
            // Get author information
            System.out.println("Enter author information");
            
            System.out.print("Enter Author First Name: ");
            String firstName = scanner.nextLine();
            while (firstName.trim().isEmpty()) {
                System.out.print("Enter Author First Name: ");
                firstName = scanner.nextLine();
            }
            
            System.out.print("Enter Author Last Name: ");
            String lastName = scanner.nextLine();
            while (lastName.trim().isEmpty()) {
                System.out.print("Enter Author Last Name: ");
                lastName = scanner.nextLine();
            }
            
            System.out.print("Enter Author Email: ");
            String email = scanner.nextLine();
            while (email.trim().isEmpty() || !email.contains("@")) {
                System.out.print("Enter Author Email: ");
                email = scanner.nextLine();
            }
            
            // Create Author and Book objects
            Author author = new Author(firstName, lastName, email);
            Book book = new Book(title, price, author, numberOfCopies);
            books.add(book);
            
            // Ask if user wants to add another book
            System.out.print("Do you want to add another book? (yes/no): ");
            continueInput = scanner.nextLine();
        }
        
        // Display books information
        System.out.println("Books Information:");
        for (Book book : books) {
            System.out.println(book);
            System.out.println();
        }
        
        // Generate report
        System.out.println("===========Library System Report==========");
        
        // Calculate total store value
        double totalStoreValue = 0;
        for (Book book : books) {
            totalStoreValue += book.calculateInventoryValue();
        }
        System.out.println("Store value: " + totalStoreValue);
        
        // Find book with highest price
        Book highestPriceBook = books.get(0);
        for (Book book : books) {
            if (book.getPrice() > highestPriceBook.getPrice()) {
                highestPriceBook = book;
            }
        }
        System.out.println("The Book with the highest price: " + highestPriceBook.getTitle());
        System.out.println("Price: " + highestPriceBook.getPrice());
        System.out.println("=======================================================================");
        
        // Find book with lowest number of copies
        Book lowestCopiesBook = books.get(0);
        for (Book book : books) {
            if (book.getNumberOfCopies() < lowestCopiesBook.getNumberOfCopies()) {
                lowestCopiesBook = book;
            }
        }
        System.out.println("The Book with the lowest number of copies: " + lowestCopiesBook.getTitle());
        System.out.println("Number of Copies: " + lowestCopiesBook.getNumberOfCopies());
        System.out.println("=======================================================================");
        
        // Find book with highest inventory value
        Book highestInventoryBook = books.get(0);
        for (Book book : books) {
            if (book.calculateInventoryValue() > highestInventoryBook.calculateInventoryValue()) {
                highestInventoryBook = book;
            }
        }
        System.out.println("The Book with the highest inventory value: " + highestInventoryBook.getTitle());
        System.out.println("Inevntory Value: " + highestInventoryBook.calculateInventoryValue());
        System.out.println("=======================================================================");
        
        scanner.close();
    }
}