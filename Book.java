public class Book {
    private String title;
    private double price;
    private Author author;
    private int numberOfCopies;
    
    // Default constructor
    public Book() {
        this.title = "";
        this.price = 0.0;
        this.author = new Author();
        this.numberOfCopies = 1;
    }
    
    // Constructor with parameters
    public Book(String title, double price, Author author, int numberOfCopies) {
        setTitle(title);
        setPrice(price);
        setAuthor(author);
        setNumberOfCopies(numberOfCopies);
    }
    
    // Getter methods
    public String getTitle() {
        return title;
    }
    
    public double getPrice() {
        return price;
    }
    
    public Author getAuthor() {
        return author;
    }
    
    public int getNumberOfCopies() {
        return numberOfCopies;
    }
    
    // Setter methods with validation
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            this.title = "";
        }
    }
    
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            this.price = 0.0;
        }
    }
    
    public void setAuthor(Author author) {
        if (author != null) {
            this.author = author;
        } else {
            this.author = new Author();
        }
    }
    
    public void setNumberOfCopies(int numberOfCopies) {
        if (numberOfCopies >= 1 && numberOfCopies <= 50) {
            this.numberOfCopies = numberOfCopies;
        } else {
            this.numberOfCopies = 1;
        }
    }
    
    // getBorrowLimitInWeeks method
    public int getBorrowLimitInWeeks() {
        if (numberOfCopies < 3) {
            return 1;
        } else if (numberOfCopies >= 3 && numberOfCopies <= 10) {
            return 3;
        } else {
            return 4;
        }
    }
    
    // calculateInventoryValue method
    public double calculateInventoryValue() {
        return price * numberOfCopies;
    }
    
    // toString method
    @Override
    public String toString() {
        return String.format("Book: %s | $%.2f | %d copies | Borrow Limit: %d weeks\n%s\nInventory Value: $%.2f",
                title, price, numberOfCopies, getBorrowLimitInWeeks(), 
                author.toString(), calculateInventoryValue());
    }
}