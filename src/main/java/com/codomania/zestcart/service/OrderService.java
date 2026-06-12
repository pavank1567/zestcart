package com.codomania.zestcart.service;

import com.codomania.zestcart.dto.OrderItemRequest;
import com.codomania.zestcart.dto.OrderRequest;
import com.codomania.zestcart.model.Customer;
import com.codomania.zestcart.model.GroceryItem;
import com.codomania.zestcart.model.Order;
import com.codomania.zestcart.model.OrderItem;
import com.codomania.zestcart.repository.CustomerRepo;
import com.codomania.zestcart.repository.GroceryRepo;
import com.codomania.zestcart.repository.OrderRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepo orderRepo;
    private final CustomerRepo customerRepo;
    private final GroceryRepo groceryRepo;

    public OrderService(OrderRepo orderRepo, CustomerRepo customerRepo, GroceryRepo groceryRepo) {
        this.orderRepo = orderRepo;
        this.customerRepo = customerRepo;
        this.groceryRepo = groceryRepo;
    }

    @Transactional
    public Order createOrder(OrderRequest orderRequest) {
        Customer customer = customerRepo.findById(orderRequest.getCustomerId()).orElseThrow(
                ()-> new RuntimeException("User Not Found"));
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderItems = prepareOrderItems(orderRequest, order);

        order.setOrderItems(orderItems);
        return orderRepo.save(order);
    }

    private List<OrderItem> prepareOrderItems(OrderRequest orderRequest, Order order){
        List<OrderItem> orderItems = new ArrayList<>();
        double totalPrice = 0.0;
        for (OrderItemRequest item : orderRequest.getItems()) {

            GroceryItem groceryItem =
                    groceryRepo.findById(item.getGroceryItemId())
                            .orElseThrow();

            if (groceryItem.getQuantity() < item.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for " + groceryItem.getName());
            }

            groceryItem.setQuantity(
                    groceryItem.getQuantity() - item.getQuantity());

            groceryRepo.save(groceryItem);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setGroceryItem(groceryItem);
            orderItem.setQuantity(item.getQuantity());

            double itemPrice = groceryItem.getPrice() * item.getQuantity();

            orderItem.setPrice(itemPrice);
            totalPrice += itemPrice;
            orderItems.add(orderItem);
        }
        order.setTotalPrice(totalPrice);
        return orderItems;
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order getOrderById(Integer orderId) {
        return orderRepo.findById(orderId).orElse(null);
    }

    public void deleteOrderById(Integer orderId) {
        orderRepo.deleteById(orderId);
    }

    public Order updateOrder(Order order) {

        return orderRepo.save(order);
    }
}
