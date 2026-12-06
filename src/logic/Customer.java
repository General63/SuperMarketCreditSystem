package logic;

public class Customer {
    private String nationalId;
    private String fullName;
    private String phoneNumber;

    // 2-argument constructor (used by your UI)
    public Customer(String nationalId, String fullName) {
        this(nationalId, fullName, "");
    }

    // 3-argument constructor (used by CreditDAO)
    public Customer(String nationalId, String fullName, String phoneNumber) {
        if (nationalId == null || nationalId.trim().isEmpty()) {
            throw new IllegalArgumentException("National ID required");
        }
        this.nationalId = nationalId;
        this.fullName = fullName;
        this.phoneNumber = (phoneNumber != null) ? phoneNumber : "";
    }

    public String getNationalId() {
        return nationalId;
    }

    // Lowercase 'n' alias required by CreditDAO
    public String getnationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        if (nationalId == null || nationalId.trim().isEmpty()) {
            throw new IllegalArgumentException("National ID required");
        }
        this.nationalId = nationalId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Lowercase 'p' alias required by CreditDAO
    public String getphoneNumber() {
        return phoneNumber;
    }
}