package com.example.demo.Entity;
import java.util.ArrayList;
import java.util.List;

public class order {
private int orderId;
private List<orderitem> items = new ArrayList<>();

public order(int orderId) {
    this.orderId = orderId;

   
}
public int getOrderId() {
    return orderId;
}

public List<orderitem> getItems() {
    return items;
}
public void setItems(List<orderitem> items) {
    this.items = items;
}
  public void addItem(fooditem foodItem, int quantity) {

        for (orderitem item : items) {
            if (item.getFoodItem().getId() == foodItem.getId()) {
                item.increaseQuantity(quantity);
                return;
            }
        }


}
public void removeItem(int foodId) {

    for (int i = 0; i < items.size(); i++) {

        orderitem item = items.get(i);

        if (item.getFoodItem().getId() == foodId) {
            items.remove(i);
            return;
        }
    }
}
    public double calculateTotal() {
        double total = 0;

        for (orderitem item : items) {
            total += item.getFoodItem().getPrice() * item.getQuantity();
        }

        return total;
    }
}