package logic;

public class Customer {
    private String nationalId;
    private String fullName;
    private String phoneNumber;
    private String password;

    public Customer(String nationalId, String fullName) {
        this(nationalId, fullName, "", "1234");
    }

    public Customer(String nationalId, String fullName, String phoneNumber) {
        this(nationalId, fullName, phoneNumber, "1234");
    }

    public Customer(String nationalId, String fullName, String phoneNumber, String password) {
        if (nationalId == null || nationalId.trim().isEmpty()) {
            throw new IllegalArgumentException("National ID required");
        }
        this.nationalId = nationalId;
        this.fullName = fullName;
        this.phoneNumber = (phoneNumber != null) ? phoneNumber : "";
        this.password = (password != null && !password.isEmpty()) ? password : "1234";
    }

    public String getNationalId() { return nationalId; }
    public String getnationalId() { return nationalId; }
    public String getFullName() { return fullName; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getphoneNumber() { return phoneNumber; }

    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
}