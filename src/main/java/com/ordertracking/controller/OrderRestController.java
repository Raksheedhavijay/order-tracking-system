package com.ordertracking.controller;

import com.ordertracking.dto.OrderItemRequest;
import com.ordertracking.dto.OrderRequest;
import com.ordertracking.dto.StatusUpdateRequest;
import com.ordertracking.model.Order;
import com.ordertracking.model.OrderItem;
import com.ordertracking.model.OrderStatusLog;
import com.ordertracking.model.User;
import com.ordertracking.service.OrderService;
import com.ordertracking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderRestController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest orderRequest) {
        try {
            User user = userService.getUserById(orderRequest.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            Order order = new Order();
            order.setUser(user);
            
            List<OrderItem> items = new ArrayList<>();
            for (OrderItemRequest itemRequest : orderRequest.getItems()) {
                OrderItem item = new OrderItem();
                item.setProductName(itemRequest.getProductName());
                item.setQuantity(itemRequest.getQuantity());
                item.setPrice(itemRequest.getPrice());
                items.add(item);
            }
            
            Order createdOrder = orderService.createOrder(order, items);
            return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable("id") Integer orderId) {
        return orderService.getOrderById(orderId)
                .map(order -> new ResponseEntity<>(order, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/user/{id}")
    public ResponseEntity<List<Order>> getOrdersByUserId(@PathVariable("id") Integer userId) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }
    
    @GetMapping("/{id}/items")
    public ResponseEntity<List<OrderItem>> getOrderItems(@PathVariable("id") Integer orderId) {
        List<OrderItem> items = orderService.getOrderItems(orderId);
        return new ResponseEntity<>(items, HttpStatus.OK);
    }
    
    @GetMapping("/{id}/status")
    public ResponseEntity<List<OrderStatusLog>> getOrderStatusLogs(@PathVariable("id") Integer orderId) {
        List<OrderStatusLog> logs = orderService.getOrderStatusLogs(orderId);
        return new ResponseEntity<>(logs, HttpStatus.OK);
    }
    
    @PostMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable("id") Integer orderId,
            @RequestBody StatusUpdateRequest request) {
        try {
            Order updatedOrder = orderService.updateOrderStatus(
                    orderId, 
                    request.getStatus(), 
                    request.getUpdatedBy(), 
                    request.getRemarks()
            );
            return new ResponseEntity<>(updatedOrder, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
}

