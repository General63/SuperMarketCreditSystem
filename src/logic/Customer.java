package logic;

public class Customer {
    private String nationalId;
    private String fullName;

    public Customer(String nationalId, String fullName) {
        this.nationalId = nationalId;
        this.fullName = fullName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getFullName() {
        return fullName;
    }
}
