import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private Customer customer;
    private List<Product> products = new ArrayList<>();
    private List<Integer> quantities = new ArrayList<>();
    private double totalAmount;
    private String status;
    private String documentType; // "Τιμολόγιο" ή "Απόδειξη"
    private Employee handledBy;  // Τροποποιήθηκε από String σε Employee

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.status = "Προς Εκτέλεση";
        this.documentType = customer.getType().equals("Pharmacy") ? "Τιμολόγιο" : "Απόδειξη";
    }

    public void addProduct(Product product, int quantity) {
        if (!product.checkStock(quantity)) {
            System.out.println("Warning: Insufficient stock for " + product.getName());
        }
        products.add(product);
        quantities.add(quantity);
        product.reduceStock(quantity);
        calculateTotal();
    }

    public void setHandledBy(Employee handledBy) {
        this.handledBy = handledBy;
    }

    public double calculateTotal() {
        totalAmount = 0;
        for (int i = 0; i < products.size(); i++) {
            totalAmount += products.get(i).getPrice() * quantities.get(i);
        }
        return totalAmount;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public void printData() {
        System.out.println("----- Order Data -----");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer AFM: " + customer.getAfm());
        System.out.println("Document Type: " + documentType);
        if (handledBy != null) {
            System.out.println("Handled By: " + handledBy.getName());
        }
        System.out.println("Products Included:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println("  - " + products.get(i).getName() + " x " + quantities.get(i));
        }
        System.out.println("Total Amount: " + totalAmount + " EUR");
        System.out.println("Status: " + status);
    }
}