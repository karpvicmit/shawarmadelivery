package com.karpenko.shawarmadelivery.presentation.service;

import com.karpenko.shawarmadelivery.domain.interractor.MenuItemInterractor;
import com.karpenko.shawarmadelivery.domain.repo.MenuItemRepo;
import org.springframework.stereotype.Service;

@Service
public class MenuItemService extends MenuItemInterractor {

    public MenuItemService(MenuItemRepo repo) {
        super(repo);
    }
}
