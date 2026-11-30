import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter customer id: ");
        int id = sc.nextInt();
        System.out.println("Enter customer name: ");
        String name = sc.next();
        customer cs = new  customer(id, name);
        sc.nextLine();
        System.out.println("Enter product id: ");
        int product = sc.nextInt();
        System.out.println("Enter product name: ");
        String productName = sc.next();
        System.out.println("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.println("Enter price: ");
        int price = sc.nextInt();
        products pr = new products(product,productName,quantity,price);

        System.out.println("\nEnter 2nd product id(2): ");
        int product1 = sc.nextInt();
        System.out.println("Enter product name(2): ");
        String productName1 = sc.next();
        System.out.println("Enter quantity(2): ");
        int quantity1 = sc.nextInt();
        System.out.println("Enter price(2): ");
        int price1 = sc.nextInt();
        products pr1 = new products(product1,productName1,quantity1,price1);


        shopping_cart cart = new shopping_cart();
        cart.addProduct(pr);
        cart.addProduct(pr1);
        System.out.println("\ncustomer information");
        cs.display_customer();
        System.out.println("\nShopping cart");
        cart.display_cart();

    }
}
public class customer {
    private int customer_id;
    private String name;

    public customer(int customer_id, String name) {
        this.customer_id= customer_id;
        this.name = name;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    void display_customer(){
        System.out.println("Customer ID: " + getCustomer_id());
        System.out.println("Name: " + getName());

   }
}
import java.util.Scanner;
public class products {
    private int product_id;
    private String product_name;
    private int price;
    private int quantity;

    public products(int product_id, String product_name, int price, int quantity) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    void display_product() {
        System.out.println("Product ID: " + getProduct_id());
        System.out.println("Product Name: " + getProduct_name());
        System.out.println("Price: " + getPrice());
        System.out.println("Quantity: " + getQuantity());
    }
    }
public class shopping_cart {
    private products p1;
    private products p2;


    void addProduct(products p){
        if (p1 == null){
            p1 = p;
        }
        else {
            p2 = p;
        }

        }
        void display_cart(){
        if (p1 != null){
            p1.display_product();
        }
        if (p2 != null){
            p2.display_product();
        }
    }
}