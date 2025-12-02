package shop;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private String name;
    private int stock;
    private List<User> observers = new ArrayList<>();

    public Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public void addObserver(User user) {
        observers.add(user);
    }

    public void removeObserver(User user) {
        observers.remove(user);
    }

    public void setStock(int stock) {
        this.stock = stock;
        notifyObservers();
    }

    private void notifyObservers() {
        for (User user : observers) {
            user.update(this);
        }
    }

    public String getName() { return name; }
    public int getStock() { return stock; }
}

