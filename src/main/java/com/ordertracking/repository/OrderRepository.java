package com.ordertracking.repository;

import com.ordertracking.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByUser_UserId(Integer userId);
    List<Order> findByCurrentStatus(String status);
    
    @Query("SELECT o.currentStatus, COUNT(o) FROM Order o GROUP BY o.currentStatus")
    List<Object[]> getStatusSummary();
}

