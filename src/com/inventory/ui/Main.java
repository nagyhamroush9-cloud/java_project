package com.inventory.ui;

import com.inventory.model.User;
import com.inventory.model.Product;
import com.inventory.model.Supplier;
import com.inventory.service.*;
import com.inventory.dao.*;
import com.inventory.data.DataStore;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;

    private static ProductService productService = new ProductService();
    private static SupplierService supplierService = new SupplierService();
    private static StockService stockService = new StockService();
    private static AlertService alertService = new AlertService();
    private static ReportService reportService = new ReportService();
    private static AuthService authService = new AuthService();

    public static void main(String[] args) {
        DataStore.loadFromFile();

        if (DataStore.products.isEmpty()) {
            loadSampleData();
        }

        while (true) {
            currentUser = null;

            while (currentUser == null) {
                System.out.println("\n=============================================");
                System.out.println("       INVENTORY MANAGEMENT SYSTEM");
                System.out.println("=============================================");
                System.out.println("1. Login");
                System.out.println("0. Exit");
                System.out.print("Choose: ");

                int choice;
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                if (choice == 0) {
                    DataStore.saveToFile();
                    System.out.println("Goodbye!");
                    System.exit(0);
                } else if (choice == 1) {
                    System.out.print("Username: ");
                    String username = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();
                    currentUser = AuthService.login(username, password);
                } else {
                    System.out.println("Invalid choice.");
                }
            }

            showMainMenu();
        }
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=============================================");
            System.out.println("MAIN MENU - Welcome " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");
            System.out.println("=============================================");

            System.out.println("1. View All Products");
            System.out.println("2. View All Suppliers");

            if (!currentUser.getRole().equals("viewer")) {
                System.out.println("3. Manage Products (Add/Update/Delete)");
                System.out.println("4. Manage Suppliers");
                System.out.println("5. Stock Movements (In/Out)");
                System.out.println("6. View Low Stock Alerts");
            }

            if (currentUser.getRole().equals("admin")) {
                System.out.println("7. Manage Users");
                System.out.println("8. Reports");
            } else if (!currentUser.getRole().equals("viewer")) {
                System.out.println("7. Reports");
            }

            System.out.println("0. Logout");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1:
                    productService.displayAllProducts();
                    break;
                case 2:
                    supplierService.displayAllSuppliers();
                    break;
                case 3:
                    if (!currentUser.getRole().equals("viewer")) {
                        productMenu();
                    }
                    break;
                case 4:
                    if (!currentUser.getRole().equals("viewer")) {
                        supplierMenu();
                    }
                    break;
                case 5:
                    if (!currentUser.getRole().equals("viewer")) {
                        stockMenu();
                    }
                    break;
                case 6:
                    if (!currentUser.getRole().equals("viewer")) {
                        alertService.checkLowStock();
                    }
                    break;
                case 7:
                    if (currentUser.getRole().equals("admin")) {
                        userManagementMenu();
                    } else if (!currentUser.getRole().equals("viewer")) {
                        reportMenu();
                    }
                    break;
                case 8:
                    if (currentUser.getRole().equals("admin")) {
                        reportMenu();
                    }
                    break;
                case 0:
                    DataStore.saveToFile();
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void productMenu() {
        while (true) {
            System.out.println("\n--- Product Management ---");
            System.out.println("1. Add New Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View All Products");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            int choice = readInt("");

            switch (choice) {
                case 1:
                    System.out.print("Product Name: ");
                    String name = scanner.nextLine();
                    int qty = readInt("Quantity: ");
                    double price = readDouble("Price: ");
                    int supplierId = readInt("Supplier ID: ");
                    int minStock = readInt("Minimum Stock: ");
                    productService.addProduct(name, qty, price, supplierId, minStock);
                    break;
                case 2:
                    int id = readInt("Product ID: ");
                    System.out.print("New Name: ");
                    String newName = scanner.nextLine();
                    int newQty = readInt("New Quantity: ");
                    double newPrice = readDouble("New Price: ");
                    int newMinStock = readInt("New Minimum Stock: ");
                    productService.updateProduct(id, newName, newQty, newPrice, newMinStock);
                    break;
                case 3:
                    int deleteId = readInt("Product ID: ");
                    productService.deleteProduct(deleteId);
                    break;
                case 4:
                    productService.displayAllProducts();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void supplierMenu() {
        while (true) {
            System.out.println("\n--- Supplier Management ---");
            System.out.println("1. Add New Supplier");
            System.out.println("2. Update Supplier");
            System.out.println("3. Delete Supplier");
            System.out.println("4. View All Suppliers");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            int choice = readInt("");

            switch (choice) {
                case 1:
                    System.out.print("Supplier Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Type (local/international): ");
                    String type = scanner.nextLine();
                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();
                    supplierService.addSupplier(name, type, phone);
                    break;
                case 2:
                    int id = readInt("Supplier ID: ");
                    System.out.print("New Name: ");
                    String newName = scanner.nextLine();
                    System.out.print("New Type: ");
                    String newType = scanner.nextLine();
                    System.out.print("New Phone: ");
                    String newPhone = scanner.nextLine();
                    SupplierDAO supplierDAO = new SupplierDAO();
                    Supplier existingSupplier = supplierDAO.getSupplierById(id);
                    if (existingSupplier != null) {
                        existingSupplier.setName(newName);
                        existingSupplier.setType(newType);
                        existingSupplier.setPhone(newPhone);
                        System.out.println("Supplier updated successfully");
                    } else {
                        System.out.println("Supplier not found");
                    }
                    break;
                case 3:
                    int deleteId = readInt("Supplier ID: ");
                    SupplierDAO supplierDAO2 = new SupplierDAO();
                    supplierDAO2.deleteSupplier(deleteId);
                    break;
                case 4:
                    supplierService.displayAllSuppliers();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void stockMenu() {
        while (true) {
            System.out.println("\n--- Stock Movements ---");
            System.out.println("1. Add Stock (In)");
            System.out.println("2. Remove Stock (Out)");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            int choice = readInt("");

            switch (choice) {
                case 1:
                    int id = readInt("Product ID: ");
                    int qty = readInt("Quantity: ");
                    System.out.print("Reason: ");
                    String reason = scanner.nextLine();
                    stockService.addStock(id, qty, reason);
                    break;
                case 2:
                    int id2 = readInt("Product ID: ");
                    int qty2 = readInt("Quantity: ");
                    System.out.print("Reason: ");
                    String reason2 = scanner.nextLine();
                    stockService.removeStock(id2, qty2, reason2);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void reportMenu() {
        while (true) {
            System.out.println("\n--- Reports ---");
            System.out.println("1. Search Product by Name");
            System.out.println("2. Total Inventory Value");
            System.out.println("3. Most Moving Products");
            System.out.println("4. Complete Inventory Report");
            System.out.println("5. Supplier Report");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            int choice = readInt("");

            switch (choice) {
                case 1:
                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();
                    List<Product> results = reportService.searchProductByName(name);
                    if (!results.isEmpty()) {
                        for (Product p : results) {
                            System.out.println(p);
                        }
                    }
                    break;
                case 2:
                    reportService.displayTotalInventoryValue();
                    break;
                case 3:
                    reportService.displayMostMovingProducts();
                    break;
                case 4:
                    reportService.displayFullReport();
                    break;
                case 5:
                    reportService.displaySupplierReport();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void userManagementMenu() {
        while (true) {
            System.out.println("\n--- User Management (Admin Only) ---");
            System.out.println("1. Add New User");
            System.out.println("2. View All Users");
            System.out.println("3. Delete User");
            System.out.println("4. Unlock Locked Account");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            int choice = readInt("");

            switch (choice) {
                case 1:
                    System.out.print("Username: ");
                    String username = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();
                    System.out.print("Role (admin/employee/viewer): ");
                    String role = scanner.nextLine();
                    authService.addUser(username, password, role);
                    break;
                case 2:
                    authService.displayAllUsers();
                    break;
                case 3:
                    int id = readInt("User ID: ");
                    authService.deleteUser(id);
                    break;
                case 4:
                    System.out.print("Username: ");
                    String lockedUser = scanner.nextLine();
                    AuthService.unlockUser(lockedUser);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void loadSampleData() {
        DataStore.users.add(new User("admin", "1234", "admin"));
        DataStore.users.add(new User("employee", "1234", "employee"));
        DataStore.users.add(new User("viewer", "1234", "viewer"));

        DataStore.suppliers.add(new Supplier("Nile Company", "local", "01001234567"));
        DataStore.suppliers.add(new Supplier("China Electronics", "international", "0086123456789"));

        DataStore.products.add(new Product("Laptop", 10, 15000, 1, 3));
        DataStore.products.add(new Product("Mouse", 50, 150, 1, 10));
        DataStore.products.add(new Product("Screen", 5, 3000, 2, 2));
    }

    // ========== Helper methods for safe input ==========
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}