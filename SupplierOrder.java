public class SupplierOrder {
    private Product product;
    private int quantity;
    private String reason;

    public SupplierOrder(Product product, int quantity, String reason) {
        this.product = product;
        this.quantity = quantity;
        this.reason = reason;
    }

    public void printData() {
        System.out.println("----- Supplier Order Data -----");
        System.out.println("Ordered Product: " + product.getName());
        System.out.println("Quantity: " + quantity + " units");
        System.out.println("Reason: " + reason);
    }
}