
public class product {

    public static int Discount = 10;
    String productName;
    int price;
    int quantity;
    public final int productID;

    product(String productName, int price, int quantity, int productID) {
        this.productName = productName;

        this.price = price;
        this.quantity = quantity;
        this.productID = productID;

    }

    public void displayDetails() {
        if (this instanceof product) {
            price = price - (price * Discount / 100);
            System.out.println("Product ID: " + productID);
            System.out.println("Name: " + productName);
            System.out.println("Price: $" + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Discount: " + Discount + "%");
        }
    }

    public static void updateDiscount(int newDiscount) {
        Discount = newDiscount;
    }

    public class Main {

        public static void main(String[] args) {
            product p1 = new product("chair", 2000, 2, 101);
            product p2 = new product("table", 3000, 3, 102);
            p1.displayDetails();
            p2.displayDetails();
            product.updateDiscount(20);
        }
    }
}
