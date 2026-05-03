package com.karpenko.shawarmadelivery.presentation.controller;

import com.karpenko.shawarmadelivery.domain.model.*;
import com.karpenko.shawarmadelivery.presentation.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Controller
public class OrderAndDeliveryController {

    private final MenuItemService menuItemService;
    private final OrderService orderService;
    private final DeliveryService deliveryService;
    private final UserService userService;
    private final SessionInfoService sessionInfoService;
    private final OrderStatusService orderStatusService;

    public OrderAndDeliveryController(MenuItemService menuItemService,
                                      OrderService orderService,
                                      DeliveryService deliveryService,
                                      UserService userService,
                                      OrderStatusService orderStatusService,
                                      SessionInfoService sessionInfoService) {
        this.menuItemService = menuItemService;
        this.orderService = orderService;
        this.deliveryService = deliveryService;
        this.userService = userService;
        this.orderStatusService = orderStatusService;
        this.sessionInfoService = sessionInfoService;
    }

    @GetMapping("/order")
    public String showOrderForm(Model model) {
        if (sessionInfoService.getCart() == null || sessionInfoService.getCart().isEmpty()){
            return "redirect:/menu";
        }
        model.addAttribute("sessionInfoService", sessionInfoService);
        return "order";
    }

    @PostMapping("/order")
    public String showOrderForm(
            @RequestParam List<Long> selectedItems,
            @RequestParam List<Integer> quantities,
            Model model
    ){
        List<MenuItem> selectedMenuItems = new ArrayList<>();
        for (int i = 0; i < selectedItems.size(); i++){
            for (int j = 0; j < quantities.get(i); j++){
                selectedMenuItems.add(menuItemService.getMenuItemById(selectedItems.get(i)));
            }
        }
        sessionInfoService.setCart(selectedMenuItems);
        model.addAttribute("sessionInfoService", sessionInfoService);
        sessionInfoService.setCart(selectedMenuItems);

        return "order";
    }

    @PostMapping("/order/submit")
    public String orderSubmit(){
        log.info(String.valueOf(sessionInfoService));

        User user = userService.getUserByEmail(sessionInfoService.getEmail());
        user.setName(sessionInfoService.getUsername());
        user.setAddress(sessionInfoService.getAddress());
        user.setPhone(sessionInfoService.getPhone());

        OrderStatus newStatus = orderStatusService.getAllOrderStatuses().stream()
                .filter(s -> s.getMessageKey().equals("order.status.new"))
                .findFirst()
                .orElse(null);

        Order order = new Order();
        order.setStatus(newStatus);
        order.setItems(sessionInfoService.getCart());
        order.setTotalPrice(sessionInfoService.getTotalPrice());
        order.setDateTime(LocalDateTime.now());
        order.setUser(user);

        Delivery delivery = new Delivery();
        delivery.setAddress(sessionInfoService.getAddress());
        delivery.setPhone(sessionInfoService.getPhone());
        delivery.setDateTime(LocalDateTime.now());
        delivery.setOrder(order);

        orderService.createOrder(delivery.getOrder());
        deliveryService.createDelivery(delivery);
        return "redirect:/menu";
    }
}
