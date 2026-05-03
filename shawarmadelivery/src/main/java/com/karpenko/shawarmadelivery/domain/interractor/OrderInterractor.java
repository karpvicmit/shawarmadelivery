package com.karpenko.shawarmadelivery.domain.interractor;

import com.karpenko.shawarmadelivery.domain.model.Order;
import com.karpenko.shawarmadelivery.domain.model.OrderStatus;
import com.karpenko.shawarmadelivery.domain.model.User;
import com.karpenko.shawarmadelivery.domain.repo.OrderRepo;

import java.util.List;

public class OrderInterractor {

    private final OrderRepo repo;

    public OrderInterractor(OrderRepo repo) {
        this.repo = repo;
    }

    public Order createOrder(Order order) {
        return repo.saveOrder(order);
    }

    public Order changeOrder(Order order) {
        return repo.updateOrder(order);
    }

    public Order updateOrderStatus(Long id, OrderStatus status) {
        return repo.updateOrderStatus(id, status);
    }

    public List<Order> getOrdersByUser(User user) {
        return repo.getOrdersByUser(user);
    }

    public List<Order> getOrdersByStatus(OrderStatus orderStatus) {
        return repo.getOrdersByStatus(orderStatus);
    }


}
