package logic;

public class Creditpurchase extends CreditTransaction {
    private String itemsDescription;

    public Creditpurchase(String date, double amount, double balanceAfter, String itemsDescription) {
        super(date, amount, balanceAfter);
        this.itemsDescription = itemsDescription;
    }

    @Override
    public String getType() {
        return "Credit Sale";
    }

    @Override
    public String getDetails() {
        return itemsDescription;
    }
}