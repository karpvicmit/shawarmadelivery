package com.karpenko.shawarmadelivery.data.repoImpls.collectionFramework;

import com.karpenko.shawarmadelivery.domain.model.MenuItem;
import com.karpenko.shawarmadelivery.domain.model.MenuSection;
import com.karpenko.shawarmadelivery.domain.repo.MenuItemRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@Repository
public class MenuItemRepoImpl implements MenuItemRepo {

    private final List<MenuItem> menuItems = new ArrayList<>();

    @Override
    public MenuItem saveMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
        return menuItem;
    }

    @Override
    public MenuItem getMenuItemById(Long id) {
        return menuItems.stream()
                .filter(menuItem -> menuItem.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public MenuItem updateMenuItem(MenuItem menuItem) {
        int index = menuItems.indexOf(menuItem);
        if (index != -1){
            menuItems.set(index, menuItem);
        }
        return menuItem;
    }

    @Override
    public List<MenuItem> getMenuItemsBySection(MenuSection section) {
        return menuItems.stream()
                .filter(menuItem -> menuItem.getMenuSection().getId().equals(section.getId()))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteMenuItem(MenuItem menuItem) {
        menuItems.remove(menuItem);
    }
}
