public class Customer {
    private int customerId;
    private String name;
    private String afm;
    private String doy;
    private String type; // "Pharmacy" ή "Retail"
    private String status;

    public Customer(int customerId, String name, String type, String afm, String doy, String status) {
        this.customerId = customerId;
        this.name = name;
        this.type = type;
        this.afm = afm;
        this.doy = doy;
        this.status = status;
    }

    public String getAfm() {
        return afm;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public void printData() {
        System.out.println("----- Customer Data -----");
        System.out.println("ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("AFM: " + afm);
        System.out.println("DOY: " + doy);
        System.out.println("Status: " + status);
    }
}