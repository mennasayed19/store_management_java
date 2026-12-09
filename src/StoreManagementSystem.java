
import java.util.Scanner;

public class StoreManagementSystem {

    public static void main() {

        Scanner input = new Scanner(System.in);


        final int MAX_PRODUCTS = 100;

        int[] productCodes = new int[MAX_PRODUCTS];
        String[] productNames = new String[MAX_PRODUCTS];
        double[] prices = new double[MAX_PRODUCTS];
        int[] stockQuantities = new int[MAX_PRODUCTS];
        int[] soldQuantities = new int[MAX_PRODUCTS];

        int productCount = 0;

        int choice;


        do {

            System.out.println("\n===== STORE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Sell Product");
            System.out.println("4. Restock Product");
            System.out.println("5. Search Product by Code");
            System.out.println("6. Show Low Stock Alert");
            System.out.println("7. Calculate Total Inventory Value");
            System.out.println("8. Show Sales Report");
            System.out.println("9. Show Best Selling Product");
            System.out.println("0. Exit");
            System.out.println("====================================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {


                case 1:

                    if (productCount == MAX_PRODUCTS) {
                        System.out.println("Error: Store is full! Cannot add more products.");
                        break;
                    }

                    System.out.print("Enter product code: ");
                    int code = input.nextInt();
                    input.nextLine();

                    boolean exists = false;

                    for (int i = 0; i < productCount; i++) {
                        if (productCodes[i] == code) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Error: Product code already exists!");
                        break;
                    }

                    System.out.print("Enter product name: ");
                    String name = input.nextLine();

                    if (name.trim().isEmpty()) {
                        System.out.println("Error: Product name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter product price: ");
                    double price = input.nextDouble();

                    if (price <= 0) {
                        System.out.println("Error: Price must be greater than 0!");
                        input.nextLine();
                        break;
                    }

                    System.out.print("Enter initial stock: ");
                    int stock = input.nextInt();
                    input.nextLine();

                    if (stock < 0) {
                        System.out.println("Error: Stock quantity cannot be negative!");
                        break;
                    }

                    productCodes[productCount] = code;
                    productNames[productCount] = name;
                    prices[productCount] = price;
                    stockQuantities[productCount] = stock;
                    soldQuantities[productCount] = 0;

                    productCount++;

                    System.out.println("Product added successfully!");

                    break;



                case 2:

                    if (productCount == 0) {
                        System.out.println("No products in the system.");
                    } else {

                        System.out.println("\n================ STORE PRODUCTS ================");

                        System.out.printf("%-10s %-20s %10s %10s %10s%n",
                                "Code", "Name", "Price", "Stock", "Sold");

                        System.out.println("================================================");

                        for (int i = 0; i < productCount; i++) {

                            System.out.printf("%-10d %-20s %10.2f %10d %10d%n",
                                    productCodes[i],
                                    productNames[i],
                                    prices[i],
                                    stockQuantities[i],
                                    soldQuantities[i]);
                        }

                        System.out.println("================================================");
                        System.out.println("Total Products: " + productCount);
                    }

                    break;



                case 3:

                    System.out.print("Enter product code: ");
                    int sellCode = input.nextInt();

                    System.out.print("Enter quantity to sell: ");
                    int quantity = input.nextInt();
                    input.nextLine();

                    // Search for product
                    int sellIndex = -1;

                    for (int i = 0; i < productCount; i++) {

                        if (productCodes[i] == sellCode) {
                            sellIndex = i;
                            break;
                        }
                    }

                    if (sellIndex == -1) {
                        System.out.println("Error: Product not found!");
                        break;
                    }

                    if (quantity <= 0) {
                        System.out.println("Error: Quantity must be greater than 0!");
                        break;
                    }

                    if (quantity > stockQuantities[sellIndex]) {

                        System.out.println("Error: Only "
                                + stockQuantities[sellIndex]
                                + " units available in stock!");

                        break;
                    }

                    double totalPrice = prices[sellIndex] * quantity;

                    stockQuantities[sellIndex] -= quantity;

                    soldQuantities[sellIndex] += quantity;

                    System.out.println("Product sold successfully!");

                    System.out.printf("Total Price: $%.2f%n", totalPrice);

                    System.out.println("Remaining Stock: "
                            + stockQuantities[sellIndex]);

                    break;


                case 4:

                    System.out.print("Enter product code: ");
                    int restockCode = input.nextInt();

                    System.out.print("Enter quantity to add: ");
                    int addedQuantity = input.nextInt();
                    input.nextLine();

                    int restockIndex = -1;

                    for (int i = 0; i < productCount; i++) {

                        if (productCodes[i] == restockCode) {
                            restockIndex = i;
                            break;
                        }
                    }

                    if (restockIndex == -1) {
                        System.out.println("Error: Product not found!");
                        break;
                    }

                    if (addedQuantity <= 0) {
                        System.out.println("Error: Quantity must be greater than 0!");
                        break;
                    }

                    stockQuantities[restockIndex] += addedQuantity;

                    System.out.println("Product restocked successfully!");

                    System.out.println("New stock: "
                            + stockQuantities[restockIndex] + " units");

                    break;



                case 5:

                    System.out.print("Enter product code: ");
                    int searchCode = input.nextInt();
                    input.nextLine();

                    int searchIndex = -1;

                    for (int i = 0; i < productCount; i++) {

                        if (productCodes[i] == searchCode) {
                            searchIndex = i;
                            break;
                        }
                    }

                    if (searchIndex == -1) {

                        System.out.println("Error: Product not found!");

                    } else {

                        System.out.println("\n===== PRODUCT DETAILS =====");

                        System.out.println("Code: "
                                + productCodes[searchIndex]);

                        System.out.println("Name: "
                                + productNames[searchIndex]);

                        System.out.printf("Price: $%.2f%n",
                                prices[searchIndex]);

                        System.out.println("Stock: "
                                + stockQuantities[searchIndex]);

                        System.out.println("Sold: "
                                + soldQuantities[searchIndex]);

                        double revenue = prices[searchIndex]
                                * soldQuantities[searchIndex];

                        System.out.printf("Total Revenue: $%.2f%n", revenue);
                    }

                    break;



                case 6:

                    int lowStockCount = 0;

                    System.out.println("\n===== LOW STOCK PRODUCTS =====");

                    System.out.printf("%-10s %-20s %10s%n",
                            "Code", "Name", "Stock");

                    for (int i = 0; i < productCount; i++) {

                        if (stockQuantities[i] < 5) {

                            System.out.printf("%-10d %-20s %10d%n",
                                    productCodes[i],
                                    productNames[i],
                                    stockQuantities[i]);

                            lowStockCount++;
                        }
                    }

                    if (lowStockCount == 0) {

                        System.out.println("All products are well stocked!");

                    }

                    System.out.println("Total Low Stock Items: "
                            + lowStockCount);

                    break;


                case 7:

                    if (productCount == 0) {

                        System.out.println("No products in the system.");

                    } else {

                        double inventoryValue = 0;

                        for (int i = 0; i < productCount; i++) {

                            inventoryValue += prices[i]
                                    * stockQuantities[i];
                        }

                        System.out.printf("Total Inventory Value: $%.2f%n",
                                inventoryValue);
                    }

                    break;


                case 8:

                    int totalUnitsSold = 0;

                    double totalRevenue = 0;

                    for (int i = 0; i < productCount; i++) {

                        totalUnitsSold += soldQuantities[i];

                        totalRevenue += prices[i]
                                * soldQuantities[i];
                    }

                    if (totalUnitsSold == 0) {

                        System.out.println("No sales recorded yet.");

                    } else {

                        double averageSaleValue = totalRevenue
                                / totalUnitsSold;

                        System.out.println("\n===== SALES REPORT =====");

                        System.out.println("Total Units Sold: "
                                + totalUnitsSold);

                        System.out.printf("Total Revenue: $%.2f%n",
                                totalRevenue);

                        System.out.printf("Average Sale Value: $%.2f%n",
                                averageSaleValue);
                    }

                    break;


                case 9:

                    if (productCount == 0) {

                        System.out.println("No sales recorded yet.");

                    } else {

                        int bestIndex = 0;

                        for (int i = 1; i < productCount; i++) {

                            if (soldQuantities[i]
                                    > soldQuantities[bestIndex]) {

                                bestIndex = i;
                            }
                        }

                        if (soldQuantities[bestIndex] == 0) {

                            System.out.println("No sales recorded yet.");

                        } else {

                            System.out.println("\n===== BEST SELLING PRODUCT =====");

                            System.out.println("Code: "
                                    + productCodes[bestIndex]);

                            System.out.println("Name: "
                                    + productNames[bestIndex]);

                            System.out.println("Price: "
                                    + prices[bestIndex]);

                            System.out.println("Stock: "
                                    + stockQuantities[bestIndex]);

                            System.out.println("Sold: "
                                    + soldQuantities[bestIndex]);
                        }
                    }

                    break;

                case 0:

                    System.out.println("Thank you for using Store Management System!");

                    break;


                default:

                    System.out.println("Invalid choice! Please try again.");

            }

        } while (choice != 0);

        input.close();
    }
}
