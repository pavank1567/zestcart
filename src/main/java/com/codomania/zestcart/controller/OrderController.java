package com.codomania.zestcart.controller;

import com.codomania.zestcart.dto.OrderRequest;
import com.codomania.zestcart.model.Order;
import com.codomania.zestcart.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {


    private final OrderService OrderService;

    public OrderController(OrderService OrderService) {
        this.OrderService = OrderService;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest order){
        Order createdOrder = OrderService.createOrder(order);
        return ResponseEntity.ok().body(createdOrder);


    }

    @GetMapping
    public ResponseEntity<?> getAllOrders(){
        List<Order> OrderList = OrderService.getAllOrders();
        return ResponseEntity.ok().body(OrderList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable Integer id){
        Order Order = OrderService.getOrderById(id);
        if(Order == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(Order);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrderById(@PathVariable Integer id){
        OrderService.deleteOrderById(id);
        return ResponseEntity.ok().build();
    }


    //Updating an Order is not preferred

//    @PutMapping
//    public ResponseEntity<?> updateOrder(@RequestBody Order Order){
//        Order updatedOrder = OrderService.updateOrder(Order);
//        return ResponseEntity.ok().body(updatedOrder);
//    }
}

