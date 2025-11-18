package sid.ecoride;

public class SID_Customer {
    private final String customerId;
    private String name;
    private String nicOrPassport;
    private String email;
    private String phone;

    public SID_Customer(String customerId, String name, String nicOrPassport, String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.nicOrPassport = nicOrPassport;
        this.email = email;
        this.phone = phone;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getNicOrPassport() { return nicOrPassport; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void setName(String name) { this.name = name; }
    public void setNicOrPassport(String nicOrPassport) { this.nicOrPassport = nicOrPassport; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return "%s | %s | %s | %s | %s".formatted(customerId, name, nicOrPassport, email, phone);
    }
}
