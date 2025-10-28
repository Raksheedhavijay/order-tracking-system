package com.ordertracking.controller;

import com.ordertracking.model.Order;
import com.ordertracking.model.OrderItem;
import com.ordertracking.model.OrderStatusLog;
import com.ordertracking.model.User;
import com.ordertracking.service.OrderService;
import com.ordertracking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
public class WebController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private OrderService orderService;
    
    @GetMapping("/")
    public String home() {
        return "index";
    }
    
    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "users";
    }
    
    @GetMapping("/users/new")
    public String showCreateUserForm(Model model) {
        model.addAttribute("user", new User());
        return "user-form";
    }
    
    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute("user") User user) {
        userService.createUser(user);
        return "redirect:/users";
    }
    
    @GetMapping("/orders")
    public String listOrders(Model model) {
        List<Order> orders = orderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "orders";
    }
    
    @GetMapping("/orders/new")
    public String showCreateOrderForm(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "order-form";
    }
    
    @GetMapping("/orders/{id}")
    public String viewOrderDetails(@PathVariable("id") Integer orderId, Model model) {
        Order order = orderService.getOrderById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        List<OrderItem> items = orderService.getOrderItems(orderId);
        List<OrderStatusLog> statusLogs = orderService.getOrderStatusLogs(orderId);
        
        model.addAttribute("order", order);
        model.addAttribute("items", items);
        model.addAttribute("statusLogs", statusLogs);
        
        return "order-details";
    }
    
    @GetMapping("/orders/{id}/update-status")
    public String showUpdateStatusForm(@PathVariable("id") Integer orderId, Model model) {
        Order order = orderService.getOrderById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        List<User> users = userService.getAllUsers();
        
        model.addAttribute("order", order);
        model.addAttribute("users", users);
        model.addAttribute("statuses", new String[]{"Placed", "Processed", "Shipped", "Delivered", "Cancelled"});
        
        return "update-status";
    }
    
    @PostMapping("/orders/{id}/update-status")
    public String updateStatus(
            @PathVariable("id") Integer orderId,
            @RequestParam("status") String status,
            @RequestParam("updatedBy") Integer updatedBy,
            @RequestParam("remarks") String remarks) {
        
        orderService.updateOrderStatus(orderId, status, updatedBy, remarks);
        return "redirect:/orders/" + orderId;
    }
    
    @GetMapping("/reports")
    public String showReports(Model model) {
        Map<String, Long> statusSummary = orderService.getStatusSummary();
        model.addAttribute("statusSummary", statusSummary);
        return "reports";
    }
}

