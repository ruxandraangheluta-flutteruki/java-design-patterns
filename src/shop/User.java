package shop;

public class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public void update(Product product) {
        System.out.println("Hi " + name + "! Product " + product.getName() + " now has stock: " + product.getStock());
    }
}

