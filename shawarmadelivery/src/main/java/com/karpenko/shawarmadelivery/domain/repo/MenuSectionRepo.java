package com.karpenko.shawarmadelivery.domain.repo;

import com.karpenko.shawarmadelivery.domain.model.MenuSection;

import java.util.List;
import java.util.Map;

public interface MenuSectionRepo {
    MenuSection saveMenuSection(MenuSection menuSection);
    MenuSection getMenuSectionById(Long id);
    MenuSection updateMenuSection(MenuSection menuSection);
    List<MenuSection> getAllMenuSections();
    void deleteMenuSection(MenuSection menuSection);
}
