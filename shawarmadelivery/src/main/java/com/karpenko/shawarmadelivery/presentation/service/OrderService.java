package com.karpenko.shawarmadelivery.presentation.service;

import com.karpenko.shawarmadelivery.domain.interractor.OrderInterractor;
import com.karpenko.shawarmadelivery.domain.repo.OrderRepo;
import org.springframework.stereotype.Service;

@Service
public class OrderService extends OrderInterractor {

    public OrderService(OrderRepo repo) {
        super(repo);
    }
}
