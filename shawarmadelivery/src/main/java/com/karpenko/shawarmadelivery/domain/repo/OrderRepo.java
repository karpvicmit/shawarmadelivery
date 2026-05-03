package com.karpenko.shawarmadelivery.domain.repo;

import com.karpenko.shawarmadelivery.domain.model.Order;
import com.karpenko.shawarmadelivery.domain.model.OrderStatus;
import com.karpenko.shawarmadelivery.domain.model.User;

import java.util.List;

public interface OrderRepo {
    Order saveOrder(Order order);
    Order getOrderById(Long id);
    Order updateOrder(Order order);
    Order updateOrderStatus(Long id, OrderStatus status);
    List<Order> getOrdersByUser(User user);
    List<Order> getOrdersByStatus(OrderStatus orderStatus);
}
