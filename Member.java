public class Member {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String subscriptionType;
    private boolean active;

    public Member(String id, String name, String email, String phone, String subscriptionType) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.subscriptionType = subscriptionType;
        this.active = true;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getSubscriptionType() { return subscriptionType; }
    public boolean isActive() { return active; }

    public void setSubscriptionType(String type) { this.subscriptionType = type; }
    public void setActive(boolean active) { this.active = active; }

    public String toString() {
        return name + " (" + subscriptionType + ")";
    }
}