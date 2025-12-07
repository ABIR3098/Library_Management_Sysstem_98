public class Book {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private double price;
    private boolean available;
    private int quantity;  // New field to track inventory
    private double purchasePrice;  // New field to track buying price

    public Book(String id, String title, String author, String isbn, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.available = true;
        this.quantity = 1;  // Default quantity
        this.purchasePrice = price;  // Default purchase price
    }

    // New constructor with quantity
    public Book(String id, String title, String author, String isbn, double price, int quantity, double purchasePrice) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.available = (quantity > 0);
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available && quantity > 0; }
    public int getQuantity() { return quantity; }
    public double getPurchasePrice() { return purchasePrice; }

    public void setAvailable(boolean available) {
        this.available = available;
        if (!available && quantity > 0) {
            quantity = 0;
        }
    }

    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.available = (quantity > 0);
    }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }

    // Method to add quantity (when buying books)
    public void addQuantity(int amount) {
        this.quantity += amount;
        this.available = (this.quantity > 0);
    }

    // Method to remove quantity (when selling/issuing books)
    public boolean removeQuantity(int amount) {
        if (this.quantity >= amount) {
            this.quantity -= amount;
            this.available = (this.quantity > 0);
            return true;
        }
        return false;
    }

    public String toString() {
        return title + " by " + author + " ($" + price + ") - Qty: " + quantity;
    }
}