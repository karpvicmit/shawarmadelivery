package com.karpenko.shawarmadelivery.presentation.service;

import com.karpenko.shawarmadelivery.domain.interractor.MenuSectionInteractor;
import com.karpenko.shawarmadelivery.domain.repo.MenuSectionRepo;
import org.springframework.stereotype.Service;

@Service
public class MenuSectionService extends MenuSectionInteractor {
    public MenuSectionService(MenuSectionRepo menuSectionRepo) {
        super(menuSectionRepo);
    }
}
