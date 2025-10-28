package com.ordertracking.controller;

import com.ordertracking.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportRestController {
    
    @Autowired
    private OrderService orderService;
    
    @GetMapping("/status-summary")
    public ResponseEntity<Map<String, Long>> getStatusSummary() {
        Map<String, Long> summary = orderService.getStatusSummary();
        return new ResponseEntity<>(summary, HttpStatus.OK);
    }
}

