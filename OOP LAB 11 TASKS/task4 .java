abstract class User {
    String name;
    String email;

    abstract void login();
}
class Product{
    String product_name;
    int price;

}
class Customer extends User {
    int customer_id;
    Product p ;


    @Override
    void login() {
        System.out.println("You have login sucessfully!!\n");
    }
    void purchaseProduct(){
        System.out.println("Name: " + name + ","+ "\nEmail: " + email + "," + "\nCustomer id: " +customer_id);
        System.out.println("Product Name: " +p.product_name + "\nProduct price: " +p.price);
    }
}

public class Task04 {
    public static void main(String[] args) {
        Product p1 = new  Product();
        Customer c1 = new Customer();
        c1.login();
        p1.product_name = "PC";
        p1.price = 200000;
        c1.p =  p1;
        c1.name = "Omama";
        c1.email = "omamatanveer07@gmail.com";
        c1.customer_id = 1;
//        System.out.println(p1.product_name + "," +p1.price);
        c1.purchaseProduct();
        System.out.println("\nYou have successfully purchased this product.");
    }
}