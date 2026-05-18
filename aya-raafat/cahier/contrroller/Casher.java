package com.example.demo.contrroller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.fooditem;
import com.example.demo.Entity.order;

@RestController
@RequestMapping("/casher")
public class Casher {
    @PostMapping("/choose_item")
public String choose_item(@RequestBody fooditem fooditem, @RequestParam int quantity, @RequestParam int id){
    order customer=new order(id);
    customer.addItem(fooditem, quantity);
    return"Done";
}
 @PostMapping("/remove_item")
    public String removeItem( @RequestParam int foodId,@RequestParam int id) {

        order customer = new order(id);
        customer.removeItem(foodId);

        return "Removed";
    }
}
