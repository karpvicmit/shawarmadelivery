package com.karpenko.shawarmadelivery.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class MenuItem {
    private Long id;
    private String name;
    private String messageKey;
    private MenuSection menuSection;
    private BigDecimal price;
}
