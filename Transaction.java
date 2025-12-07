import java.util.Date;

public class Transaction {
    private String id;
    private String bookId;
    private String memberId;
    private String type; // ISSUE, RETURN, SALE
    private Date issueDate;
    private Date dueDate;
    private Date returnDate;
    private double amount;
    private String status;

    // Constructor for issue/return
    public Transaction(String id, String bookId, String memberId,
                       Date issueDate, Date dueDate, String status) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.type = "ISSUE";
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    // Constructor for sale
    public Transaction(String id, String bookId, String type,
                       String customer, Date date, Date returnDate, double amount) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = customer;
        this.type = type;
        this.issueDate = date;
        this.returnDate = returnDate;
        this.amount = amount;
        this.status = "COMPLETED";
    }

    // Getters and setters
    public String getId() { return id; }
    public String getBookId() { return bookId; }
    public String getMemberId() { return memberId; }
    public String getType() { return type; }
    public Date getIssueDate() { return issueDate; }
    public Date getDueDate() { return dueDate; }
    public Date getReturnDate() { return returnDate; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String toString() {
        return "Transaction " + id + ": " + bookId + " -> " + memberId + " (" + status + ")";
    }
}