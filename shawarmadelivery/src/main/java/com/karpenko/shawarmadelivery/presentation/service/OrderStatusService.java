package com.karpenko.shawarmadelivery.presentation.service;

import com.karpenko.shawarmadelivery.domain.repo.OrderStatusRepo;
import com.karpenko.shawarmadelivery.domain.interractor.OrderStatusInteractor;
import org.springframework.stereotype.Service;

@Service
public class OrderStatusService extends OrderStatusInteractor {
    public OrderStatusService(OrderStatusRepo orderStatusRepo) {
        super(orderStatusRepo);
    }
}
