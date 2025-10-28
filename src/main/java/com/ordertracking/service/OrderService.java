package com.ordertracking.service;

import com.ordertracking.model.Order;
import com.ordertracking.model.OrderItem;
import com.ordertracking.model.OrderStatusLog;
import com.ordertracking.model.User;
import com.ordertracking.repository.OrderRepository;
import com.ordertracking.repository.OrderItemRepository;
import com.ordertracking.repository.OrderStatusLogRepository;
import com.ordertracking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private OrderStatusLogRepository orderStatusLogRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public Order createOrder(Order order, List<OrderItem> items) {
        // Calculate total amount
        BigDecimal totalAmount = items.stream()
                .map(item -> item.getPrice().multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        order.setTotalAmount(totalAmount);
        order.setCurrentStatus("Placed");
        
        // Save order
        Order savedOrder = orderRepository.save(order);
        
        // Save order items
        for (OrderItem item : items) {
            item.setOrder(savedOrder);
            orderItemRepository.save(item);
        }
        
        // Create initial status log
        OrderStatusLog statusLog = new OrderStatusLog();
        statusLog.setOrder(savedOrder);
        statusLog.setStatus("Placed");
        statusLog.setUpdatedBy(order.getUser());
        statusLog.setRemarks("Order placed successfully");
        orderStatusLogRepository.save(statusLog);
        
        return savedOrder;
    }
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Optional<Order> getOrderById(Integer orderId) {
        return orderRepository.findById(orderId);
    }
    
    public List<Order> getOrdersByUserId(Integer userId) {
        return orderRepository.findByUser_UserId(userId);
    }
    
    public List<OrderItem> getOrderItems(Integer orderId) {
        return orderItemRepository.findByOrder_OrderId(orderId);
    }
    
    public List<OrderStatusLog> getOrderStatusLogs(Integer orderId) {
        return orderStatusLogRepository.findByOrder_OrderIdOrderByTimestampDesc(orderId);
    }
    
    public Order updateOrderStatus(Integer orderId, String newStatus, Integer updatedByUserId, String remarks) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        
        User updatedBy = userRepository.findById(updatedByUserId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + updatedByUserId));
        
        // Update order status
        order.setCurrentStatus(newStatus);
        Order updatedOrder = orderRepository.save(order);
        
        // Create status log
        OrderStatusLog statusLog = new OrderStatusLog();
        statusLog.setOrder(order);
        statusLog.setStatus(newStatus);
        statusLog.setUpdatedBy(updatedBy);
        statusLog.setRemarks(remarks);
        orderStatusLogRepository.save(statusLog);
        
        return updatedOrder;
    }
    
    public Map<String, Long> getStatusSummary() {
        List<Object[]> results = orderRepository.getStatusSummary();
        Map<String, Long> summary = new HashMap<>();
        
        for (Object[] result : results) {
            String status = (String) result[0];
            Long count = (Long) result[1];
            summary.put(status, count);
        }
        
        return summary;
    }
}

