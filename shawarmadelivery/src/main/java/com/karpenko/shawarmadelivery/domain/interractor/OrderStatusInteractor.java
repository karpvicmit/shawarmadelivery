package com.karpenko.shawarmadelivery.domain.interractor;

import com.karpenko.shawarmadelivery.domain.model.OrderStatus;
import com.karpenko.shawarmadelivery.domain.repo.OrderStatusRepo;

import java.util.List;

public class OrderStatusInteractor {
    private final OrderStatusRepo repo;

    public OrderStatusInteractor(OrderStatusRepo repo) {
        this.repo = repo;
    }

    public OrderStatus saveOrderStatus(OrderStatus orderStatus) {
        return repo.saveOrderStatus(orderStatus);
    }

    public OrderStatus getOrderStatusById(Long id) {
        return repo.getOrderStatusById(id);
    }

    public OrderStatus updateOrderStatus(OrderStatus orderStatus) {
        return repo.updateOrderStatus(orderStatus);
    }

    public List<OrderStatus> getAllOrderStatuses() {
        return repo.getAllOrderStatuses();
    }

    public void deleteOrderStatus(OrderStatus orderStatus) {
        repo.deleteOrderStatus(orderStatus);
    }
}
