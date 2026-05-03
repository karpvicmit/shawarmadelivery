package com.karpenko.shawarmadelivery.domain.repo;

import com.karpenko.shawarmadelivery.domain.model.Delivery;

public interface DeliveryRepo {
    Delivery saveDelivery(Delivery delivery);
    Delivery getDeliveryById(Long id);
    Delivery updateDelivery(Delivery delivery);
}
