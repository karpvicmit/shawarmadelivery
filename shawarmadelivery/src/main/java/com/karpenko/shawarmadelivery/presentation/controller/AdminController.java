package com.karpenko.shawarmadelivery.presentation.controller;

import com.karpenko.shawarmadelivery.domain.model.OrderStatus;
import com.karpenko.shawarmadelivery.domain.interractor.OrderStatusInteractor;
import com.karpenko.shawarmadelivery.presentation.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final OrderService orderService;
    private final OrderStatusInteractor orderStatusInteractor;

    public AdminController(OrderService orderService, OrderStatusInteractor orderStatusInteractor) {
        this.orderService = orderService;
        this.orderStatusInteractor = orderStatusInteractor;
    }

    @GetMapping
    public String showAdminPage(Model model) {
        OrderStatus newStatus = orderStatusInteractor.getAllOrderStatuses().stream()
                .filter(s -> s.getMessageKey().equals("order.status.new"))
                .findFirst()
                .orElse(null);
        model.addAttribute("newOrders", orderService.getOrdersByStatus(newStatus));
        model.addAttribute("orderStatuses", orderStatusInteractor.getAllOrderStatuses());
        return "admin";
    }

    @PostMapping("orders/update/{id}")
    public String updateOrderStatus(@PathVariable Long id,
                                    @RequestParam Long statusId) {
        OrderStatus status = orderStatusInteractor.getOrderStatusById(statusId);
        orderService.updateOrderStatus(id, status);
        OrderStatus confirmedStatus = orderStatusInteractor.getAllOrderStatuses().stream()
                .filter(s -> s.getMessageKey().equals("order.status.confirmed"))
                .findFirst()
                .orElse(null);
        log.info(orderService.getOrdersByStatus(confirmedStatus).toString());
        return "redirect:/admin";
    }

    @GetMapping("/orders/filter")
    public String getOrdersByStatus(
            @RequestParam Long statusId,
            Model model
    ) {
        OrderStatus newStatus = orderStatusInteractor.getAllOrderStatuses().stream()
                .filter(s -> s.getMessageKey().equals("order.status.new"))
                .findFirst()
                .orElse(null);
        OrderStatus filterStatus = orderStatusInteractor.getOrderStatusById(statusId);
        model.addAttribute("newOrders", orderService.getOrdersByStatus(newStatus));
        model.addAttribute("filterOrders", orderService.getOrdersByStatus(filterStatus));
        model.addAttribute("orderStatuses", orderStatusInteractor.getAllOrderStatuses());
        return "admin";
    }

}
