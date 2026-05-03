package com.karpenko.shawarmadelivery.conf;

import com.karpenko.shawarmadelivery.domain.model.MenuItem;
import com.karpenko.shawarmadelivery.domain.model.MenuSection;
import com.karpenko.shawarmadelivery.domain.model.OrderStatus;
import com.karpenko.shawarmadelivery.domain.repo.MenuItemRepo;
import com.karpenko.shawarmadelivery.domain.repo.MenuSectionRepo;
import com.karpenko.shawarmadelivery.domain.repo.OrderStatusRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;


@Component
public class ApplicationStartupRunner implements CommandLineRunner {

    private final MenuItemRepo menuItemRepo;
    private final MenuSectionRepo menuSectionRepo;
    private final OrderStatusRepo orderStatusRepo;

    public ApplicationStartupRunner(MenuItemRepo menuItemRepo, MenuSectionRepo menuSectionRepo, OrderStatusRepo orderStatusRepo) {
        this.menuItemRepo = menuItemRepo;
        this.menuSectionRepo = menuSectionRepo;
        this.orderStatusRepo = orderStatusRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        // Initialize Menu Sections
        MenuSection mainMenu = menuSectionRepo.saveMenuSection(new MenuSection(1L, "Main Menu", "menu.main_menu", 1));
        MenuSection snacks = menuSectionRepo.saveMenuSection(new MenuSection(2L, "Snacks", "menu.snacks", 2));
        MenuSection extras = menuSectionRepo.saveMenuSection(new MenuSection(3L, "Extras", "menu.extras", 3));
        MenuSection sauses = menuSectionRepo.saveMenuSection(new MenuSection(4L, "Sauces", "menu.sauses", 4));

        // Initialize Menu Items
        menuItemRepo.saveMenuItem(new MenuItem(1L, "Гиро в лаваше L", "menu.item.gyro_lavash_l", mainMenu, BigDecimal.valueOf(240)));
        menuItemRepo.saveMenuItem(new MenuItem(2L, "Гиро в лаваше XL", "menu.item.gyro_lavash_xl", mainMenu, BigDecimal.valueOf(290)));
        menuItemRepo.saveMenuItem(new MenuItem(3L, "Гиро в лепешке", "menu.item.gyro_flatbread", mainMenu, BigDecimal.valueOf(240)));
        menuItemRepo.saveMenuItem(new MenuItem(4L, "Гиро в пите", "menu.item.gyro_pita", mainMenu, BigDecimal.valueOf(240)));
        menuItemRepo.saveMenuItem(new MenuItem(5L, "Шаурма L", "menu.item.shawarma_l", mainMenu, BigDecimal.valueOf(240)));
        menuItemRepo.saveMenuItem(new MenuItem(6L, "Шаурма XL", "menu.item.shawarma_xl", mainMenu, BigDecimal.valueOf(290)));
        menuItemRepo.saveMenuItem(new MenuItem(7L, "Люля кебаб на углях в лаваше", "menu.item.lulya_lavash", mainMenu, BigDecimal.valueOf(330)));
        menuItemRepo.saveMenuItem(new MenuItem(8L, "Люля на углях в лепешке", "menu.item.lulya_flatbread", mainMenu, BigDecimal.valueOf(330)));
        menuItemRepo.saveMenuItem(new MenuItem(9L, "Чизбургер куринный", "menu.item.cheeseburger", mainMenu, BigDecimal.valueOf(230)));
        menuItemRepo.saveMenuItem(new MenuItem(10L, "Блэкбургер", "menu.item.blackburger", mainMenu, BigDecimal.valueOf(230)));
        menuItemRepo.saveMenuItem(new MenuItem(11L, "Хот-Дог", "menu.item.hotdog", mainMenu, BigDecimal.valueOf(150)));

        menuItemRepo.saveMenuItem(new MenuItem(12L, "Фри L", "menu.item.fries_l", snacks, BigDecimal.valueOf(120)));
        menuItemRepo.saveMenuItem(new MenuItem(13L, "Фри XL", "menu.item.fries_xl", snacks, BigDecimal.valueOf(150)));
        menuItemRepo.saveMenuItem(new MenuItem(14L, "По-деревенски", "menu.item.rustic", snacks, BigDecimal.valueOf(150)));
        menuItemRepo.saveMenuItem(new MenuItem(15L, "Наггетсы", "menu.item.nuggets", snacks, BigDecimal.valueOf(120)));
        menuItemRepo.saveMenuItem(new MenuItem(16L, "Французкий Хот-дог", "menu.item.french_hotdog", snacks, BigDecimal.valueOf(150)));

        menuItemRepo.saveMenuItem(new MenuItem(17L, "Халапеньо", "menu.item.jalapeno", extras, BigDecimal.valueOf(40)));
        menuItemRepo.saveMenuItem(new MenuItem(18L, "Сыр", "menu.item.cheese", extras, BigDecimal.valueOf(40)));

        menuItemRepo.saveMenuItem(new MenuItem(19L, "Фирменный от Шефа", "menu.item.chef_sauce", sauses, BigDecimal.valueOf(40)));
        menuItemRepo.saveMenuItem(new MenuItem(20L, "Томатный", "menu.item.tomato_sauce", sauses, BigDecimal.valueOf(40)));
        menuItemRepo.saveMenuItem(new MenuItem(21L, "Барбекю", "menu.item.bbq_sauce", sauses, BigDecimal.valueOf(40)));
        menuItemRepo.saveMenuItem(new MenuItem(22L, "Сырный", "menu.item.cheese_sauce", sauses, BigDecimal.valueOf(40)));
        menuItemRepo.saveMenuItem(new MenuItem(23L, "Чесночный", "menu.item.garlic_sauce", sauses, BigDecimal.valueOf(40)));
        menuItemRepo.saveMenuItem(new MenuItem(24L, "Кисло-сладкий", "menu.item.sweet_sour_sauce", sauses, BigDecimal.valueOf(40)));

        // Initialize Order Statuses
        orderStatusRepo.saveOrderStatus(new OrderStatus(1L, "New", "order.status.new"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(2L, "Confirmed", "order.status.confirmed"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(3L, "Preparing", "order.status.preparing"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(4L, "Ready", "order.status.ready"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(5L, "In Transit", "order.status.in_transit"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(6L, "Delivered", "order.status.delivered"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(7L, "Returned", "order.status.returned"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(8L, "Cancelled", "order.status.cancelled"));
        orderStatusRepo.saveOrderStatus(new OrderStatus(9L, "Error", "order.status.error"));
    }

}
