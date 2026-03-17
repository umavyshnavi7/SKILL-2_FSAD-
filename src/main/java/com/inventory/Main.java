package com.inventory;

public class Main {

    public static void main(String[] args) {
        ProductDao dao = new ProductDao();

        // INSERT multiple products
        System.out.println("=== INSERT ===");
        dao.addProduct(new Product("Laptop", "15-inch gaming laptop", 75000.00, 10));
        dao.addProduct(new Product("Mouse", "Wireless optical mouse", 999.00, 50));
        dao.addProduct(new Product("Keyboard", "Mechanical RGB keyboard", 3500.00, 30));

        // RETRIEVE by id
        System.out.println("\n=== RETRIEVE ===");
        dao.getProduct(1);

        // UPDATE price and quantity
        System.out.println("\n=== UPDATE ===");
        dao.updateProduct(2, 849.00, 45);

        // DELETE discontinued product
        System.out.println("\n=== DELETE ===");
        dao.deleteProduct(3);

        // Verify deletion
        System.out.println("\n=== VERIFY DELETE ===");
        dao.getProduct(3);

        HibernateUtil.shutdown();
    }
}
