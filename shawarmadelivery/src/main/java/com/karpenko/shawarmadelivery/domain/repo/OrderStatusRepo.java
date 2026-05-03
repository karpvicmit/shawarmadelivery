package com.karpenko.shawarmadelivery.domain.repo;

import com.karpenko.shawarmadelivery.domain.model.OrderStatus;

import java.util.List;

public interface OrderStatusRepo {
    OrderStatus saveOrderStatus(OrderStatus orderStatus);
    OrderStatus getOrderStatusById(Long id);
    OrderStatus updateOrderStatus(OrderStatus orderStatus);
    List<OrderStatus> getAllOrderStatuses();
    void deleteOrderStatus(OrderStatus orderStatus);
}
