package com.example.demo.Entity;

public class ChooseItemRequest {

     private int id;
    private int quantity;
    private fooditem foodItem;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public fooditem getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(fooditem fooditem) {
        this.foodItem = fooditem;
    }
}
