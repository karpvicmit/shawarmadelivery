package com.karpenko.shawarmadelivery.domain.repo;

import com.karpenko.shawarmadelivery.domain.model.MenuItem;
import com.karpenko.shawarmadelivery.domain.model.MenuSection;

import java.util.List;

public interface MenuItemRepo {
    MenuItem saveMenuItem(MenuItem menuItem);
    MenuItem getMenuItemById(Long id);
    MenuItem updateMenuItem(MenuItem menuItem);
    List<MenuItem> getMenuItemsBySection(MenuSection section);
    void deleteMenuItem(MenuItem menuItem);
}
