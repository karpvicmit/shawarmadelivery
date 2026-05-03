package com.karpenko.shawarmadelivery.presentation.controller;

import com.karpenko.shawarmadelivery.domain.model.MenuItem;
import com.karpenko.shawarmadelivery.domain.model.MenuSection;
import com.karpenko.shawarmadelivery.presentation.service.MenuItemService;
import com.karpenko.shawarmadelivery.presentation.service.MenuSectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/menu")
public class MenuController {

    private final MenuSectionService menuSectionService;
    private final MenuItemService menuItemService;

    public MenuController(MenuSectionService menuSectionService, MenuItemService menuItemService) {
        this.menuSectionService = menuSectionService;
        this.menuItemService = menuItemService;
    }

    @GetMapping
    public String showMenu(Model model){
        List<MenuSection> sections = menuSectionService.getAllMenuSections();
        Map<MenuSection, List<MenuItem>> menuItemBySection = sections.stream()
                .collect(Collectors.toMap(
                        section -> section,
                        section -> menuItemService.getMenuItemsBySection(section)
                ));
        model.addAttribute("menuItemBySection", menuItemBySection);
        return "menu";
    }
}
