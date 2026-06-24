public class Product {
    private int productId;
    private String name;
    private String category;
    private double price;
    private int stockQuantity;
    private int safetyLimit;
    private Supplier supplier;

    public Product(int productId, String name, String category, double price, int stockQuantity, int safetyLimit) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.safetyLimit = safetyLimit;
    }

    public boolean checkStock(int quantity) {
        return this.stockQuantity >= quantity;
    }

    public int getAvailableStock() {
        return stockQuantity;
    }

    public void reduceStock(int quantity) {
        this.stockQuantity -= quantity;
    }

    public void updateStock(int receivedQuantity) {
        this.stockQuantity += receivedQuantity;
    }

    public boolean isBelowSafetyLimit() {
        return stockQuantity < safetyLimit;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getSafetyLimit() {
        return safetyLimit;
    }

    public void printData() {
        System.out.println("----- Product Data -----");
        System.out.println("ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price + " EUR");
        System.out.println("Available Quantity: " + stockQuantity);
        System.out.println("Safety Limit: " + safetyLimit);
        if (supplier != null) {
            System.out.println("Supplier: " + supplier.getCompanyName());
        }
    }
}