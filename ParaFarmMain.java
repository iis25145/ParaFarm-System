import java.util.ArrayList;
import java.util.List;

public class ParaFarmMain {
    public static void main(String[] args) {
        // Δημιουργία Προμηθευτή (για πληρότητα)
        Supplier mainSupplier = new Supplier(1, "PharmaCorp A.E", "2101234567", "orders@pharma.gr");

        // ---- Κατάλογος Προϊόντων
        List<Product> productCatalogue = new ArrayList<>();
        Product product1 = new Product(1, "Thermometer", "paramedical", 12.50, 80, 30);
        Product product2 = new Product(2, "Shoes", "paramedical", 35.00, 45, 20);
        Product product3 = new Product(3, "Cream", "cosmetic", 18.00, 25, 40);
        Product product4 = new Product(4, "makeup", "cosmetic", 22.00, 60, 25);
        
        product1.setSupplier(mainSupplier);
        product2.setSupplier(mainSupplier);
        product3.setSupplier(mainSupplier);
        product4.setSupplier(mainSupplier);

        productCatalogue.add(product1);
        productCatalogue.add(product2);
        productCatalogue.add(product3);
        productCatalogue.add(product4);
        System.out.println("Object product1 has been created.");
        System.out.println("Object product2 has been created.");
        System.out.println("Object product3 has been created.");
        System.out.println("Object product4 has been created.");
        System.out.println("4 Product objects have been created and added to the catalogue.");

        // ---- Κατάλογος Πελατών
        List<Customer> customerCatalogue = new ArrayList<>();
        Customer customer1 = new Customer(1, "Farmakeio Papadopoulou", "Pharmacy", "099845210", "DOY Kalamarias", "OK");
        Customer customer2 = new Customer(2, "Farmakeio Nikolaidis", "Pharmacy", "078632145", "DOY Evosmou", "OK");
        Customer customer3 = new Customer(3, "Georgiou Maria", "Retail", "112233445", "DOY Thessalonikis", "OK");
        
        customerCatalogue.add(customer1);
        customerCatalogue.add(customer2);
        customerCatalogue.add(customer3);
        System.out.println("3 Customer objects have been created and added to the catalogue.");

        // ---- Κατάλογος Υπαλλήλων (Βάσει Εκφώνησης)
        List<Employee> employeeCatalogue = new ArrayList<>();
        Employee employee1 = new Employee("Antoniou", "Warehouse", "warehouse_user");
        Employee employee2 = new Employee("Eleftheriou", "Customer Service", "service_user");
        Employee employee3 = new Employee("Sotiriou", "Cashier", "cashier_user");
        Employee employee4 = new Employee("Seller1", "Sales", "sales_user");
        
        employeeCatalogue.add(employee1);
        employeeCatalogue.add(employee2);
        employeeCatalogue.add(employee3);
        employeeCatalogue.add(employee4);
        System.out.println("4 Employee objects have been created and added to the catalogue.");

        // ---- Παραγγελίες ----
        List<Order> orderCatalogue = new ArrayList<>();
        
        Order order1 = new Order(101, customer1);
        order1.addProduct(product1, 10);
        order1.addProduct(product3, 5);
        order1.setHandledBy(employee4);
        orderCatalogue.add(order1);
        System.out.println("Object order1 has been created.");

        Order order2 = new Order(102, customer1);
        order2.addProduct(product2, 8);
        order2.addProduct(product4, 12);
        order2.setHandledBy(employee4);
        orderCatalogue.add(order2);
        System.out.println("Object order2 has been created.");

        Order order3 = new Order(103, customer2);
        order3.addProduct(product3, 20);
        order3.addProduct(product4, 10);
        order3.addProduct(product1, 6);
        order3.setHandledBy(employee4);
        orderCatalogue.add(order3);
        System.out.println("Object order3 has been created.");

        Order order4 = new Order(104, customer3);
        order4.addProduct(product1, 1);
        order4.addProduct(product4, 2);
        order4.setHandledBy(employee3);
        orderCatalogue.add(order4);
        System.out.println("Object order4 has been created.");

        // ---- Διαγραφή order2 (ακύρωση πριν προωθηθεί)
        orderCatalogue.remove(order2);
        System.out.println("Object order2 has been deleted (cancelled before processing).");

        // ---- Έλεγχος & Αναπλήρωση Αποθέματος (Δημιουργία Παραγγελίας Προμηθευτή)
        List<SupplierOrder> supplierOrderCatalogue = new ArrayList<>();
        System.out.println("\nChecking stock levels for replenishment...");
        for (Product p : productCatalogue) {
            if (p.isBelowSafetyLimit()) {
                int reorderQty = 50;
                System.out.println("Stock of " + p.getName() + " is below safety limit. Reordering " + reorderQty + " units.");
                
                // Αυτόματη δημιουργία αντικειμένου Παραγγελίας Προμηθευτή
                SupplierOrder newSupplierOrder = new SupplierOrder(p, reorderQty, "Stock fell below safety limit (" + p.getAvailableStock() + " < " + p.getSafetyLimit() + ")");
                supplierOrderCatalogue.add(newSupplierOrder);
                
                // Ενημέρωση του τρέχοντος αποθέματος
                p.updateStock(reorderQty);
            }
        }

        // ---- ΤΕΛΙΚΗ ΕΚΤΥΠΩΣΗ ΚΑΤΑΛΟΓΩΝ (Και οι 5 βάσει εκφώνησης)
        System.out.println("\n=======================================");
        System.out.println("======= FINAL CATALOGUE PRINTS ========");
        System.out.println("=======================================");

        System.out.println("\n==== 1. Product Catalogue ====");
        for (Product p : productCatalogue) {
            p.printData();
            System.out.println();
        }

        System.out.println("\n==== 2. Customer Catalogue ====");
        for (Customer c : customerCatalogue) {
            c.printData();
            System.out.println();
        }

        System.out.println("\n==== 3. Employee Catalogue ====");
        for (Employee e : employeeCatalogue) {
            e.printData();
            System.out.println();
        }

        System.out.println("\n==== 4. Order Catalogue ====");
        for (Order o : orderCatalogue) {
            o.printData();
            System.out.println();
        }

        System.out.println("\n==== 5. Supplier Order Catalogue ====");
        for (SupplierOrder so : supplierOrderCatalogue) {
            so.printData();
            System.out.println();
        }
    }
}