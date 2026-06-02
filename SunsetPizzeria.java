import java.util.*;
class Constants {
    static final double TAX_RATE = 0.12;
    static final double DELIVERY_THRESHOLD = 499;
    static final double DELIVERY_CHARGE = 40;
    static final double COUPON_THRESHOLD = 999;
}
abstract class MenuItem {
    String name;
    String description;
    double price;
    MenuItem(String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }
    abstract void display();
}
class Pizza extends MenuItem {
    Pizza(String name, String description, double price) {
        super(name, description, price);
    }
    @Override
    void display() {
        System.out.println(name + " - " + description + " (\u20B9" + price + ")");
    }
}
class CartItem {
    MenuItem item;
    int quantity;
    CartItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }
}
public class SunsetPizzeria {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<CartItem> cart = new ArrayList<>();
    static double totalAmount = 0;
    static List<MenuItem> vegPizzas = Arrays.asList(
            new Pizza("Farmhouse", "Mushrooms, capsicum & onions", 299),
            new Pizza("Margherita", "Cheese-loaded pizza", 249),
            new Pizza("Veggie Paradise", "Tomatoes, corn & jalapenos", 319),
            new Pizza("Paneer Delight", "Paneer, capsicum & onion", 349),
            new Pizza("Cheese Burst", "Extra cheese explosion", 369)
    );
    static List<MenuItem> nonVegPizzas = Arrays.asList(
            new Pizza("Chicken Dominator", "Chicken, onion & paprika", 399),
            new Pizza("Pepperoni Feast", "Spicy pepperoni overload", 449),
            new Pizza("BBQ Chicken", "Chicken, BBQ sauce & cheese", 429),
            new Pizza("Chicken Tikka", "Tikka masala on pizza", 459),
            new Pizza("Spicy Chicken", "Spicy grilled chicken toppings", 409)
    );
    static List<MenuItem> breads = Arrays.asList(
            new Pizza("Garlic Bread", "Crispy garlic butter bread", 129),
            new Pizza("Veg Parcel", "Stuffed veg cheese parcel", 99),
            new Pizza("Non-Veg Parcel", "Stuffed chicken cheese parcel", 119)
    );
    static List<MenuItem> beverages = Arrays.asList(
            new Pizza("Coke", "500ml bottle", 50),
            new Pizza("Pepsi", "500ml bottle", 50),
            new Pizza("Sprite", "500ml bottle", 50),
            new Pizza("Thumbs Up", "500ml bottle", 50)
    );
    static List<MenuItem> desserts = Arrays.asList(
            new Pizza("Choco Lava Cake", "Melted chocolate center", 129),
            new Pizza("Brownie", "Rich and fudgy chocolate brownie", 149),
            new Pizza("Red Velvet Lava Cake", "Red velvet with chocolate filling", 179)
    );
    static List<MenuItem> combos = Arrays.asList(
            new Pizza("Farmhouse Pizza + Garlic Bread", "Combo offer", 399),
            new Pizza("Chicken Dominator Pizza + Garlic Bread", "Combo offer", 499),
            new Pizza("Veggie Paradise Pizza + Choco Lava Cake", "Combo offer", 429),
            new Pizza("BBQ Chicken Pizza + Choco Lava Cake", "Combo offer", 549),
            new Pizza("Veggie Paradise Pizza + Thumbs Up", "Combo offer", 379),
            new Pizza("Chicken Tikka Pizza + Thumbs Up", "Combo offer", 499),
            new Pizza("Margherita Pizza + Garlic Bread + Coke", "Triple delight", 449),
            new Pizza("Pepperoni Feast Pizza + Garlic Bread + Coke", "Triple delight", 599),
            new Pizza("Margherita Pizza + Brownie + Sprite", "Sweet combo", 469),
            new Pizza("Pepperoni Feast Pizza + Brownie + Sprite", "Sweet combo", 599)
    );
    static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    static void login() {
        clearScreen();
        String username, email;        
        try {
            System.out.print("Enter your username: ");
            username = sc.nextLine();
            
            while (true) {
                System.out.print("Enter your email: ");
                email = sc.nextLine();
                
                String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
                if (email.matches(emailPattern)) {
                    break;
                } else {
                    System.out.println("Invalid email format. Please enter a valid email (e.g., user@domain.com)");
                }
            }
            clearScreen();
            System.out.println("Welcome to Sunset Pizzeria, " + username);
            showCategories(username);
        } catch (Exception e) {
            System.out.println("An error occurred during login. Please try again.");
            login();
        }
    }
    static void showCategories(String username) {
        while (true) {
            try {
                clearScreen();
                System.out.println("Welcome " + username);
                System.out.println("\n=== MENU CATEGORIES ===");
                System.out.println("1. Veg Pizzas\n2. Non-Veg Pizzas\n3. Breads\n4. Beverages\n5. Desserts\n6. Combos\n7. View Cart\n8. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> displayMenu(vegPizzas, "Veg Pizzas");
                    case 2 -> displayMenu(nonVegPizzas, "Non-Veg Pizzas");
                    case 3 -> displayMenu(breads, "Breads");
                    case 4 -> displayMenu(beverages, "Beverages");
                    case 5 -> displayMenu(desserts, "Desserts");
                    case 6 -> displayMenu(combos, "Combos");
                    case 7 -> manageCart();
                    case 8 -> {
                        System.out.println("Thank you for visiting Sunset Pizzeria! Goodbye!");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("An unexpected error occurred. Please try again.");
                sc.nextLine();
            }
        }
    }
    static void displayMenu(List<MenuItem> menu, String category) {
        clearScreen();
        System.out.println("=== " + category + " Menu ===");
        for (int i = 0; i < menu.size(); i++) {
            System.out.print((i + 1) + ". ");
            menu.get(i).display();
        }
        System.out.println("0. Back to Categories");
        while (true) {
            try {
                System.out.print("Choose items to add to cart (single number or space-separated numbers, 0 to return): ");
                sc.nextLine(); // Clear buffer
                String input = sc.nextLine();
                String[] choices = input.trim().split("\\s+");
                
                if (choices.length == 1 && choices[0].equals("0")) return;

                if (choices.length == 1) {
                    int choice = Integer.parseInt(choices[0]);
                    if (choice > 0 && choice <= menu.size()) {
                        addToCart(menu.get(choice - 1));
                    } else {
                        System.out.println("Invalid choice. Try again.");
                    }
                } else {
                    List<MenuItem> selectedItems = new ArrayList<>();
                    for (String choiceStr : choices) {
                        int choice = Integer.parseInt(choiceStr);
                        if (choice > 0 && choice <= menu.size()) {
                            selectedItems.add(menu.get(choice - 1));
                        } else {
                            throw new IllegalArgumentException("Invalid choice in selection: " + choice);
                        }
                    }
                    addToCart(selectedItems);
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numbers.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + " Try again.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred. Please try again.");
            }
        }
    }
    static void addToCart(MenuItem item) {
        try {
            System.out.print("Enter quantity for " + item.name + " (1 or more): ");
            int qty = sc.nextInt();
            if (qty <= 0) {
                throw new IllegalArgumentException("Quantity must be positive.");
            }
            for (CartItem cartItem : cart) {
                if (cartItem.item.name.equals(item.name)) {
                    cartItem.quantity += qty;
                    totalAmount += item.price * qty;
                    System.out.println(item.name + " added to cart.");
                    return;
                }
            }
            cart.add(new CartItem(item, qty));
            totalAmount += item.price * qty;
            System.out.println(item.name + " added to cart.");
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number.");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error adding item to cart: " + e.getMessage());
            sc.nextLine();
        }
    }
    static void addToCart(List<MenuItem> items) {
        try {
            for (MenuItem item : items) {
                System.out.print("Enter quantity for " + item.name + " (1 or more): ");
                int qty = sc.nextInt();
                if (qty <= 0) {
                    throw new IllegalArgumentException("Quantity must be positive.");
                }
                for (CartItem cartItem : cart) {
                    if (cartItem.item.name.equals(item.name)) {
                        cartItem.quantity += qty;
                        totalAmount += item.price * qty;
                        System.out.println(item.name + " added to cart.");
                        break;
                    }
                }
                if (!cart.stream().anyMatch(cartItem -> cartItem.item.name.equals(item.name))) {
                    cart.add(new CartItem(item, qty));
                    totalAmount += item.price * qty;
                    System.out.println(item.name + " added to cart.");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number.");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error adding items to cart: " + e.getMessage());
            sc.nextLine();
        }
    }
    static void manageCart() {
        while (true) {
            try {
                clearScreen();
                System.out.println("=== CART MANAGEMENT ===");
                if (cart.isEmpty()) {
                    System.out.println("Your cart is empty.");
                    System.out.println("1. Back to Categories");
                    if (sc.nextInt() == 1) return;
                    continue;
                }
                displayCart();
                System.out.println("\n1. Modify Quantity\n2. Remove Item\n3. Checkout\n4. Back to Categories");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> modifyQuantity();
                    case 2 -> removeItem();
                    case 3 -> checkout();
                    case 4 -> { return; }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("An unexpected error occurred. Please try again.");
                sc.nextLine();
            }
        }
    }
    static void displayCart() {
        System.out.println("Items in your cart:");
        for (int i = 0; i < cart.size(); i++) {
            CartItem item = cart.get(i);
            System.out.printf("%d. %s x%d - \u20B9%.2f%n", 
                (i + 1), item.item.name, item.quantity, (item.item.price * item.quantity));
        }
    }
    static void modifyQuantity() {
        try {
            displayCart();
            System.out.print("Enter item number to modify (0 to cancel): ");
            int index = sc.nextInt() - 1;
            if (index == -1) return;
            
            if (index >= 0 && index < cart.size()) {
                System.out.print("Enter new quantity (0 to remove): ");
                int newQty = sc.nextInt();
                if (newQty < 0) {
                    throw new IllegalArgumentException("Quantity cannot be negative.");
                }                
                CartItem item = cart.get(index);
                totalAmount -= item.item.price * item.quantity;
                if (newQty == 0) {
                    cart.remove(index);
                } else {
                    item.quantity = newQty;
                    totalAmount += item.item.price * newQty;
                }
                System.out.println("Cart updated.");
            } else {
                System.out.println("Invalid item number.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number.");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            sc.nextLine();
        }
    }
    static void removeItem() {
        try {
            displayCart();
            System.out.print("Enter item number to remove (0 to cancel): ");
            int index = sc.nextInt() - 1;
            if (index == -1) return;
            
            if (index >= 0 && index < cart.size()) {
                CartItem item = cart.remove(index);
                totalAmount -= item.item.price * item.quantity;
                System.out.println(item.item.name + " removed from cart.");
            } else {
                System.out.println("Invalid item number.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number.");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error removing item: " + e.getMessage());
            sc.nextLine();
        }
    }
    static void checkout() {
        try {
            clearScreen();
            System.out.println("=== CHECKOUT ===");
            if (cart.isEmpty()) {
                System.out.println("Your cart is empty. Returning to categories...");
                sc.nextLine();
                sc.nextLine();
                return;
            }
            displayCart();
            double subtotal = totalAmount;
            double deliveryCharge = (subtotal >= Constants.DELIVERY_THRESHOLD) ? 0 : Constants.DELIVERY_CHARGE;
            double discount = applyCoupon(subtotal);
            double tax = subtotal * Constants.TAX_RATE;
            double total = subtotal + tax + deliveryCharge - discount;
            System.out.println("\n------------------------");
            System.out.printf("Subtotal: \u20B9%.2f%n", subtotal);
            System.out.printf("Delivery Charges: \u20B9%.2f%n", deliveryCharge);
            System.out.printf("Discount: \u20B9%.2f%n", discount);
            System.out.printf("Taxes (%.0f%%): \u20B9%.2f%n", Constants.TAX_RATE * 100, tax);
            System.out.println("------------------------");
            System.out.printf("Total Amount: \u20B9%.2f%n", total);
            System.out.println("\n1. Proceed to Payment\n2. Back to Categories");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            if (choice == 1) payment(total);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Returning to categories...");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error during checkout: " + e.getMessage());
            sc.nextLine();
        }
    }
    static double applyCoupon(double subtotal) {
        try {
            if (subtotal < Constants.COUPON_THRESHOLD) {
                System.out.println("Add \u20B9" + (Constants.COUPON_THRESHOLD - subtotal) + " more to avail coupons.");
                return 0;
            }
            System.out.println("\nYour current subtotal: \u20B9" + subtotal);
            System.out.println("Available coupons:");
            System.out.println("- PIZZAPARTY: \u20B9250 off (min order \u20B9999)");
            System.out.println("- YUM300: \u20B9300 off (min order \u20B91199)");
            System.out.println("- PIZZATIME: \u20B9500 off (min order \u20B91599)");
            System.out.print("Enter coupon code (or type 'NONE' to skip): ");
            sc.nextLine();
            String coupon = sc.nextLine().toUpperCase();
            double discount = switch (coupon) {
                case "PIZZAPARTY" -> 250;
                case "YUM300" -> (subtotal >= 1199) ? 300 : 0;
                case "PIZZATIME" -> (subtotal >= 1599) ? 500 : 0;
                default -> 0;
            };        
            if (discount == 0 && !coupon.equals("NONE")) {
                System.out.println("Invalid coupon or minimum amount not met.");
            }
            return discount;
        } catch (Exception e) {
            System.out.println("Error applying coupon: " + e.getMessage());
            return 0;
        }
    }
    static void payment(double amount) {
        payment(amount, 1);
    }
    static void payment(double amount, int method) {
        try {
            clearScreen();
            System.out.println("=== PAYMENT ===");
            if (method == 1) {
                System.out.println("1. UPI\n2. Net Banking\n3. Cash on Delivery");
                System.out.print("Choose payment method: ");
                method = sc.nextInt();
            }            
            if (method < 1 || method > 3) {
                throw new IllegalArgumentException("Invalid payment method.");
            }            
            System.out.printf("\nAmount to be paid: \u20B9%.2f%n", amount);
            System.out.print("Confirm payment? (1 for Yes, 2 for No): ");
            int confirm = sc.nextInt();
            if (confirm != 1) {
                throw new Exception("Payment cancelled by user.");
            }            
            int deliveryTime = new Random().nextInt(26) + 25;
            System.out.println("\nThank you for choosing Sunset Pizzeria!");
            System.out.println("Order received.");
            System.out.println("Your order will be delivered in " + deliveryTime + " mins.");
            System.out.println("Goodbye!");            
            cart.clear();
            totalAmount = 0;
            System.exit(0);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Payment cancelled.");
            sc.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage() + " Try again.");
            payment(amount);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        }
    }
    public static void main(String[] args) {
        login();
    }
}