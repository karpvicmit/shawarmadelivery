package com.karpenko.shawarmadelivery.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MenuSection {
    private Long id;
    private String name;
    private String messageKey;
    private Integer order;
}
