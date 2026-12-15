
package com.Sprint;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class RestaurantNotFoundException extends Exception {
    public RestaurantNotFoundException(String message) {
        super(message);
    }
}

class DuplicateRestaurantException extends Exception {
    public DuplicateRestaurantException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class Restaurant {

    int restaurantId;
    String restaurantName;
    String ownerName;
    String foodType;
    String location;

    HashMap<String, Double> foodMenu = new HashMap<>();

    boolean offerAvailable;
    String offerFoodName;
    int offerQuantity;
    double offerDiscount;

    Restaurant(int restaurantId, String restaurantName,
               String ownerName, String foodType, String location) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.ownerName = ownerName;
        this.foodType = foodType;
        this.location = location;
    }

    void display() {
        System.out.println("Restaurant ID: " + restaurantId);
        System.out.println("Restaurant Name: " + restaurantName);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Food Type: " + foodType);
        System.out.println("Location: " + location);
        System.out.println("------------------------");
    }

    // Display Available Food
    void displayFood() {

        if (foodMenu.isEmpty()) {
            System.out.println("No Food Available!");
            return;
        }

        System.out.println("Available Food Menu:");

        for (Map.Entry<String, Double> entry :
                foodMenu.entrySet()) {

            System.out.println(entry.getKey() +
                    " - Rs. " + entry.getValue());
        }
    }
}

public class RestaurantManagementSystem {

    static HashMap<Integer, Restaurant> restaurants =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Adding a Restaurant
    static void addRestaurant()
            throws DuplicateRestaurantException {

        System.out.print("Enter Restaurant ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (restaurants.containsKey(id)) {
            throw new DuplicateRestaurantException(
                    "Restaurant ID already exists!");
        }

        System.out.print("Enter Restaurant Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();

        System.out.print("Enter Food Type: ");
        String food = sc.nextLine();

        System.out.print("Enter Restaurant Location (City/Area): ");
        String location = sc.nextLine();

        Restaurant r = new Restaurant(id, name, owner, food, location);

        restaurants.put(id, r);

        System.out.println("Restaurant Added Successfully!");
    }

    // Display All Restaurants
    static void displayRestaurants() {

        if (restaurants.isEmpty()) {
            System.out.println("No Restaurants Available!");
            return;
        }

        for (Map.Entry<Integer, Restaurant> entry :
                restaurants.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Restaurant By ID
    static Restaurant searchRestaurant()
            throws RestaurantNotFoundException {

        System.out.print("Enter Restaurant ID: ");
        int id = sc.nextInt();

        if (!restaurants.containsKey(id)) {
            throw new RestaurantNotFoundException(
                    "Restaurant Not Found!");
        }

        Restaurant r = restaurants.get(id);
        r.display();

        return r;
    }

    // Delete Restaurant
    static void deleteRestaurant()
            throws RestaurantNotFoundException {

        System.out.print("Enter Restaurant ID: ");
        int id = sc.nextInt();

        if (!restaurants.containsKey(id)) {
            throw new RestaurantNotFoundException(
                    "Restaurant Not Found!");
        }

        restaurants.remove(id);

        System.out.println("Restaurant Deleted Successfully!");
    }

    // Search By Food Type
    static void searchByFoodType() {

        sc.nextLine();

        System.out.print("Enter Food Type: ");
        String food = sc.nextLine().trim();

        boolean found = false;

        for (Restaurant r : restaurants.values()) {

            if (r.foodType.trim().equalsIgnoreCase(food)) {
                r.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Restaurants Found!");
        }
    }

    // Search Restaurants By Location
    static void searchByLocation() {

        sc.nextLine();

        System.out.print("Enter Location (City/Area): ");
        String searchLocation = sc.nextLine().trim();

        boolean found = false;

        for (Restaurant r : restaurants.values()) {

            if (r.location.trim().equalsIgnoreCase(searchLocation)) {
                r.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Restaurants Found In This Location!");
        }
    }

    // Add Food
    static void addFood()
            throws RestaurantNotFoundException,
                   InvalidPriceException {

        System.out.print("Enter Restaurant ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!restaurants.containsKey(id)) {
            throw new RestaurantNotFoundException(
                    "Restaurant Not Found!");
        }

        Restaurant r = restaurants.get(id);

        System.out.print("Enter Food Name: ");
        String food = sc.nextLine();

        if (r.foodMenu.containsKey(food)) {
            System.out.println("Food Already Exists!");
            return;
        }

        System.out.print("Enter Food Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Food Price Must Be Greater Than Zero!");
        }

        r.foodMenu.put(food, price);

        System.out.println("Food Added Successfully!");
    }

    // Display Available Food
    static void availableFood()
            throws RestaurantNotFoundException {

        System.out.print("Enter Restaurant ID: ");
        int id = sc.nextInt();

        if (!restaurants.containsKey(id)) {
            throw new RestaurantNotFoundException(
                    "Restaurant Not Found!");
        }

        Restaurant r = restaurants.get(id);

        System.out.println("Restaurant Name: " + r.restaurantName);

        r.displayFood();
    }

    // Add Restaurant Offers For Particular Food
    static void addOffers()
            throws RestaurantNotFoundException {

        System.out.print("Enter Restaurant ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!restaurants.containsKey(id)) {
            throw new RestaurantNotFoundException(
                    "Restaurant Not Found!");
        }

        Restaurant r = restaurants.get(id);

        System.out.print("Is Offer Available? (yes/no): ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {

            if (r.foodMenu.isEmpty()) {
                System.out.println("No Food Available In Menu!");
                return;
            }

            r.displayFood();

            System.out.print("Enter Food Name For Offer: ");
            String foodName = sc.nextLine().trim();

            String actualFoodName = null;

            // Check food name without case sensitivity
            for (String food : r.foodMenu.keySet()) {

                if (food.equalsIgnoreCase(foodName)) {
                    actualFoodName = food;
                    break;
                }
            }

            if (actualFoodName == null) {
                System.out.println("Food Not Available In Menu!");
                return;
            }

            System.out.print("Enter Minimum Food Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Enter Discount Amount: ");
            double discount = sc.nextDouble();

            if (quantity <= 0 || discount <= 0) {

                r.offerAvailable = false;

                throw new IllegalArgumentException(
                        "Invalid Offer Details!");
            }

            r.offerFoodName = actualFoodName;
            r.offerQuantity = quantity;
            r.offerDiscount = discount;
            r.offerAvailable = true;

            System.out.println("Offer Added Successfully!");

        } else {

            r.offerAvailable = false;
            r.offerFoodName = null;

            System.out.println("No Offer Available!");
        }
    }

    // Display Available Offers
    static void displayOffers() {

        System.out.println("Available Restaurant Offers:");

        boolean found = false;

        for (Restaurant r : restaurants.values()) {

            if (r.offerAvailable) {

                System.out.println("------------------------");
                System.out.println("Restaurant: " +
                        r.restaurantName);

                System.out.println("Food Name: " +
                        r.offerFoodName);

                System.out.println("Buy " +
                        r.offerQuantity + " or more items");

                System.out.println("Get Rs. " +
                        r.offerDiscount + " Discount");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Offers Available!");
        }
    }

    // Order Food and Calculate Bill
    static void orderFood()
            throws RestaurantNotFoundException,
                   InvalidPriceException {

        System.out.print("Enter Restaurant ID: ");
        int id = sc.nextInt();

        if (!restaurants.containsKey(id)) {
            throw new RestaurantNotFoundException(
                    "Restaurant Not Found!");
        }

        Restaurant r = restaurants.get(id);

        System.out.println("Welcome To " + r.restaurantName);

        r.displayFood();

        if (r.foodMenu.isEmpty()) {
            return;
        }

        sc.nextLine();

        System.out.print("Enter Food Name: ");
        String food = sc.nextLine().trim();

        String actualFoodName = null;

        // Find food name without case sensitivity
        for (String item : r.foodMenu.keySet()) {

            if (item.equalsIgnoreCase(food)) {
                actualFoodName = item;
                break;
            }
        }

        if (actualFoodName == null) {
            System.out.println("Food Not Available!");
            return;
        }

        System.out.print("Enter Food Quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity Must Be Greater Than Zero!");
        }

        double price = r.foodMenu.get(actualFoodName);

        double totalBill = price * quantity;

        System.out.println("Food Name: " + actualFoodName);
        System.out.println("Food Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: Rs. " + totalBill);

        // Apply Offer Only For Particular Food
        if (r.offerAvailable &&
                actualFoodName.equalsIgnoreCase(r.offerFoodName) &&
                quantity >= r.offerQuantity) {

            System.out.println("Offer Available For " +
                    r.offerFoodName);

            System.out.print(
                    "Do You Want To Apply Offer? (yes/no): ");

            String offerChoice = sc.next();

            if (offerChoice.equalsIgnoreCase("yes")) {

                totalBill = totalBill - r.offerDiscount;

                if (totalBill < 0) {
                    totalBill = 0;
                }

                System.out.println("Discount Applied: Rs. " +
                        r.offerDiscount);
            }

        } else {

            System.out.println("No Offers Applicable For This Food!");
        }

        System.out.println("Final Total Bill: Rs. " + totalBill);

        System.out.println("Order Placed Successfully!");
    }

    // Cancel Order
    static void cancelOrder() {

        System.out.print("Are You Sure You Want To Cancel Order? ");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("yes")) {

            System.out.println("Order Cancelled Successfully!");

        } else {

            System.out.println("Order Not Cancelled!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {

            try {

                System.out.println(
                        "\n===== RESTAURANT MANAGEMENT SYSTEM =====");

                System.out.println("1. Add Restaurant");
                System.out.println("2. Display All Restaurants");
                System.out.println("3. Search Restaurant");
                System.out.println("4. Delete Restaurant");
                System.out.println("5. Search By Food Type");
                System.out.println("6. Search By Location");
                System.out.println("7. Add Food Available");
                System.out.println("8. Display Available Food");
                System.out.println("9. Add Restaurant Offers");
                System.out.println("10. Display Available Offers");
                System.out.println("11. Order Food and Total Bill");
                System.out.println("12. Cancel Order");
                System.out.println("13. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                case 1:
                    addRestaurant();
                    break;

                case 2:
                    displayRestaurants();
                    break;

                case 3:
                    searchRestaurant();
                    break;

                case 4:
                    deleteRestaurant();
                    break;

                case 5:
                    searchByFoodType();
                    break;

                case 6:
                    searchByLocation();
                    break;

                case 7:
                    addFood();
                    break;

                case 8:
                    availableFood();
                    break;

                case 9:
                    addOffers();
                    break;

                case 10:
                    displayOffers();
                    break;

                case 11:
                    orderFood();
                    break;

                case 12:
                    cancelOrder();
                    break;

                case 13:
                    System.out.println("Thank You For Visiting!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
                }

            } catch (RestaurantNotFoundException |
                     DuplicateRestaurantException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please Enter Valid Input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 13);

        sc.close();
    }
}
