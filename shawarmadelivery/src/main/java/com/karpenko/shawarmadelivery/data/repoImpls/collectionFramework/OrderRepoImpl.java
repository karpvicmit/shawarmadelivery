package com.karpenko.shawarmadelivery.data.repoImpls.collectionFramework;

import com.karpenko.shawarmadelivery.domain.model.Order;
import com.karpenko.shawarmadelivery.domain.model.OrderStatus;
import com.karpenko.shawarmadelivery.domain.model.User;
import com.karpenko.shawarmadelivery.domain.repo.OrderRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class OrderRepoImpl implements OrderRepo {

    private final List<Order> orders = new ArrayList<>();
    private AtomicLong nextId = new AtomicLong(1);
    @Override
    public Order saveOrder(Order order) {
        order.setId(nextId.getAndIncrement());
        orders.add(order);
        return order;
    }

    @Override
    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Order updateOrder(Order order) {
        int index = orders.indexOf(order);
        if (index != -1) {
            orders.set(index, order);
        }
        return order;
    }

    @Override
    public Order updateOrderStatus(Long id, OrderStatus status) {
        var order = getOrderById(id);
        order.setStatus(status);
        return updateOrder(order);
    }

    @Override
    public List<Order> getOrdersByUser(User user) {
        return orders.stream()
                .filter(order -> order.getUser().getId().equals(user.getId()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> getOrdersByStatus(OrderStatus orderStatus) {
        return orders.stream()
                .filter(order -> order.getStatus().getId().equals(orderStatus.getId()))
                .collect(Collectors.toList());
    }

}
