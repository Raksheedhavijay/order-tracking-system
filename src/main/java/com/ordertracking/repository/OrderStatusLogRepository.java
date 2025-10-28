package com.ordertracking.repository;

import com.ordertracking.model.OrderStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderStatusLogRepository extends JpaRepository<OrderStatusLog, Integer> {
    List<OrderStatusLog> findByOrder_OrderIdOrderByTimestampDesc(Integer orderId);
}

