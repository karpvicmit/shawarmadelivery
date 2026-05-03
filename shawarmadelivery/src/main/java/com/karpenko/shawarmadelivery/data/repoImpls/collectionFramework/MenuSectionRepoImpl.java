package com.karpenko.shawarmadelivery.data.repoImpls.collectionFramework;

import com.karpenko.shawarmadelivery.domain.model.MenuSection;
import com.karpenko.shawarmadelivery.domain.repo.MenuSectionRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MenuSectionRepoImpl implements MenuSectionRepo {

    private final List<MenuSection> menuSections = new ArrayList<>();

    @Override
    public MenuSection saveMenuSection(MenuSection menuSection) {
        menuSections.add(menuSection);
        return menuSection;
    }

    @Override
    public MenuSection getMenuSectionById(Long id) {
        return menuSections.stream()
                .filter(section -> section.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public MenuSection updateMenuSection(MenuSection menuSection) {
        int index = menuSections.indexOf(menuSection);
        if (index != -1) {
            menuSections.set(index, menuSection);
        }
        return menuSection;
    }

    @Override
    public List<MenuSection> getAllMenuSections() {
        return new ArrayList<>(menuSections);
    }

    @Override
    public void deleteMenuSection(MenuSection menuSection) {
        menuSections.remove(menuSection);
    }
}
