package com.example.demo.Entity;

public class orderitem {
  private fooditem FoodItem;
private int quantity;

public orderitem(fooditem foodItem, int quantity) {
    FoodItem = foodItem;
    this.quantity = quantity;
}
public fooditem getFoodItem() {
        return FoodItem;
    }
    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity(int quantity) {
        this.quantity+=quantity;
    }
}
