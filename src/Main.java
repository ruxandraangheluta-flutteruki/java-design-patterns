import shop.CartManager;
import shop.Product;
import shop.User;

public class Main {
    public static void main(String[] args) {
        CartManager cart = CartManager.getInstance();
        cart.addItem();
        cart.addItem();

        Product laptop = new Product("Laptop", 10);
        User alice = new User("Alice");
        User bob = new User("Bob");

        laptop.addObserver(alice);
        laptop.addObserver(bob);

        laptop.setStock(8);
        laptop.setStock(5);
    }
}
