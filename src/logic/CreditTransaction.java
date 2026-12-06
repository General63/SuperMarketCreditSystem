package logic;

public class CreditTransaction {
    private String date;
    private String type;
    private String details;
    private double amount;
    private double balanceAfter;

    public CreditTransaction(String date, String type, String details, double amount, double balanceAfter) {
        this.date = date;
        this.type = type;
        this.details = details;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public String getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    public String getDetails() {
        return details;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }
}