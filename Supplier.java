public class Supplier {
    private int supplierId;
    private String companyName;
    private String phone;
    private String email;

    public Supplier(int supplierId, String companyName, String phone, String email) {
        this.supplierId = supplierId;
        this.companyName = companyName;
        this.phone = phone;
        this.email = email;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void printData() {
        System.out.println("----- Supplier Data -----");
        System.out.println("ID: " + supplierId);
        System.out.println("Company: " + companyName);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}