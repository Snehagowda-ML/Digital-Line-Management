public class Token {
    private int tokenNumber;
    private String customerName;
    private String status;
    private boolean priority;

    public Token(int tokenNumber, String customerName, boolean priority) {
        this.tokenNumber = tokenNumber;
        this.customerName = customerName;
        this.status = "WAITING";
        this.priority = priority;
    }

    public int getTokenNumber() { return tokenNumber; }
    public String getCustomerName() { return customerName; }
    public String getStatus() { return status; }
    public boolean isPriority() { return priority; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        String tag = priority ? "[PRIORITY] " : "";
        return "Token #" + tokenNumber + " | " + tag + customerName + " | " + status;
    }
}