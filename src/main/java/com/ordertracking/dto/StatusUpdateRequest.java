package com.ordertracking.dto;

import lombok.Data;

@Data
public class StatusUpdateRequest {
    private String status;
    private Integer updatedBy;
    private String remarks;
}

