public class Employee {
    private String name;
    private String role;
    private String accountType;

    public Employee(String name, String role, String accountType) {
        this.name = name;
        this.role = role;
        this.accountType = accountType;
    }

    public String getName() {
        return name;
    }

    public void printData() {
        System.out.println("----- Employee Data -----");
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Account Type: " + accountType);
    }
}