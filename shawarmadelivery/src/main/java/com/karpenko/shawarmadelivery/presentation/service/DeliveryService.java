package com.karpenko.shawarmadelivery.presentation.service;

import com.karpenko.shawarmadelivery.domain.interractor.DeliveryInterractor;
import com.karpenko.shawarmadelivery.domain.repo.DeliveryRepo;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService extends DeliveryInterractor {
    public DeliveryService(DeliveryRepo repo) {
        super(repo);
    }
}
