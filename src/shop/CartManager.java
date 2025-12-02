package shop;

public class CartManager {
    private static CartManager instance;
    private int totalItems = 0;

    private CartManager() {}

    public static CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addItem() {
        totalItems++;
        System.out.println("Item added to cart. Total items: " + totalItems);
    }
}
