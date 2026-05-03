package com.karpenko.shawarmadelivery.domain.interractor;

import com.karpenko.shawarmadelivery.domain.model.MenuItem;
import com.karpenko.shawarmadelivery.domain.model.MenuSection;
import com.karpenko.shawarmadelivery.domain.repo.MenuItemRepo;
import org.springframework.stereotype.Repository;

import java.util.List;


public class MenuItemInterractor {
    private final MenuItemRepo repo;

    public MenuItemInterractor(MenuItemRepo repo) {
        this.repo = repo;
    }

    public MenuItem saveMenuItem(MenuItem menuItem) {
        return repo.saveMenuItem(menuItem);
    }

    public MenuItem getMenuItemById(Long id) {
        return repo.getMenuItemById(id);
    }

    public List<MenuItem> getMenuItemsBySection(MenuSection section) {
        return repo.getMenuItemsBySection(section);
    }

    public MenuItem updateMenuItem(MenuItem menuItem) {
        return repo.updateMenuItem(menuItem);
    }

    public void deleteMenuItem(MenuItem menuItem) {
        repo.deleteMenuItem(menuItem);
    }
}
