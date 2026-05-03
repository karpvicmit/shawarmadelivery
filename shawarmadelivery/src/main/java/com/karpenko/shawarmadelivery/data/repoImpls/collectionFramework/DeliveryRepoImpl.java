package com.karpenko.shawarmadelivery.data.repoImpls.collectionFramework;

import com.karpenko.shawarmadelivery.domain.model.Delivery;
import com.karpenko.shawarmadelivery.domain.repo.DeliveryRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DeliveryRepoImpl implements DeliveryRepo {

    private final List<Delivery> deliveries = new ArrayList<>();

    @Override
    public Delivery saveDelivery(Delivery delivery) {
        deliveries.add(delivery);
        return delivery;
    }

    @Override
    public Delivery getDeliveryById(Long id) {
        return deliveries.stream()
                .filter(delivery -> delivery.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Delivery updateDelivery(Delivery delivery) {
        int index = deliveries.indexOf(delivery);
        if (index != -1) {
            deliveries.set(index, delivery);
        }
        return delivery;
    }
}
