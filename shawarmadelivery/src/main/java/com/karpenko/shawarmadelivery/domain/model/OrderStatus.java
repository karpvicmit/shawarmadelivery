package com.karpenko.shawarmadelivery.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderStatus {
    private Long id;
    private String name;
    private String messageKey;
}
