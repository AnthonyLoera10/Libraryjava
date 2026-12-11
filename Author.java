public class Author {
    private String firstName;
    private String lastName;
    private String email;
    
    // Default constructor
    public Author() {
        this.firstName = "";
        this.lastName = "";
        this.email = "";
    }
    
    // Constructor with parameters
    public Author(String firstName, String lastName, String email) {
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
    }
    
    // Getter methods
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    // Setter methods with validation
    public void setFirstName(String firstName) {
        if (firstName != null && !firstName.trim().isEmpty()) {
            this.firstName = firstName;
        } else {
            this.firstName = "";
        }
    }
    
    public void setLastName(String lastName) {
        if (lastName != null && !lastName.trim().isEmpty()) {
            this.lastName = lastName;
        } else {
            this.lastName = "";
        }
    }
    
    public void setEmail(String email) {
        if (email != null && !email.trim().isEmpty() && email.contains("@")) {
            this.email = email;
        } else {
            this.email = "";
        }
    }
    
    // toString method
    @Override
    public String toString() {
        return "Author: " + firstName + " " + lastName + " (" + email + ")";
    }
}