package com.example.demo.Entity;

public class fooditem {
    int id;
    String name;
    double price;
 public fooditem(int id ,String name,double price){
    this.id=id;
    this.name=name;
    this.price=price;
 }
 public int getId() {
    return id;
 }
 public void setId(int id) {
    this.id = id;
 }
 public String getName() {
    return name;
 }
 public void setName(String name) {
    this.name = name;
 }
 public double getPrice() {

   return price;
 }

 
}
