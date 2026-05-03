package com.karpenko.shawarmadelivery.domain.interractor;

import com.karpenko.shawarmadelivery.domain.model.Delivery;
import com.karpenko.shawarmadelivery.domain.repo.DeliveryRepo;

public class DeliveryInterractor {

    private final DeliveryRepo repo;

    public DeliveryInterractor(DeliveryRepo repo) {
        this.repo = repo;
    }

    public Delivery createDelivery(Delivery delivery){
        return repo.saveDelivery(delivery);
    }

    public Delivery changeDelivery(Delivery delivery){
        return repo.updateDelivery(delivery);
    }

    public Delivery getDeliveryById(Long id){
        return repo.getDeliveryById(id);
    }
}
