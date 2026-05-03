package com.karpenko.shawarmadelivery.data.repoImpls.collectionFramework;

import com.karpenko.shawarmadelivery.domain.model.OrderStatus;
import com.karpenko.shawarmadelivery.domain.repo.OrderStatusRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderStatusRepoImpl implements OrderStatusRepo {

    private final List<OrderStatus> orderStatuses = new ArrayList<>();

    @Override
    public OrderStatus saveOrderStatus(OrderStatus orderStatus) {
        orderStatuses.add(orderStatus);
        return orderStatus;
    }

    @Override
    public OrderStatus getOrderStatusById(Long id) {
        return orderStatuses.stream()
                .filter(status -> status.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public OrderStatus updateOrderStatus(OrderStatus orderStatus) {
        int index = orderStatuses.indexOf(orderStatus);
        if (index != -1) {
            orderStatuses.set(index, orderStatus);
        }
        return orderStatus;
    }

    @Override
    public List<OrderStatus> getAllOrderStatuses() {
        return new ArrayList<>(orderStatuses);
    }

    @Override
    public void deleteOrderStatus(OrderStatus orderStatus) {
        orderStatuses.remove(orderStatus);
    }
}
