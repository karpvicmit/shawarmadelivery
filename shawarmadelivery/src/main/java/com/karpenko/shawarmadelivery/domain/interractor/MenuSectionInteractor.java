package com.karpenko.shawarmadelivery.domain.interractor;

import com.karpenko.shawarmadelivery.domain.model.MenuSection;
import com.karpenko.shawarmadelivery.domain.repo.MenuSectionRepo;

import java.util.Comparator;
import java.util.List;

public class MenuSectionInteractor {
    private final MenuSectionRepo repo;

    public MenuSectionInteractor(MenuSectionRepo repo) {
        this.repo = repo;
    }

    public MenuSection saveMenuSection(MenuSection menuSection) {
        return repo.saveMenuSection(menuSection);
    }

    public MenuSection getMenuSectionById(Long id) {
        return repo.getMenuSectionById(id);
    }

    public MenuSection updateMenuSection(MenuSection menuSection) {
        return repo.updateMenuSection(menuSection);
    }

    public List<MenuSection> getAllMenuSections() {
        return repo.getAllMenuSections().stream()
                .sorted(Comparator.comparing(MenuSection::getOrder))
                .toList();
    }

    public void deleteMenuSection(MenuSection menuSection) {
        repo.deleteMenuSection(menuSection);
    }
}
