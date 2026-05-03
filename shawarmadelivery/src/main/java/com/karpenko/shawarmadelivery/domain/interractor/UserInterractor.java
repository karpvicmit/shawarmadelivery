package com.karpenko.shawarmadelivery.domain.interractor;

import com.karpenko.shawarmadelivery.domain.exception.UserAlreadyExistsException;
import com.karpenko.shawarmadelivery.domain.model.User;
import com.karpenko.shawarmadelivery.domain.repo.UserRepo;

public class UserInterractor {

    private UserRepo repo;

    public UserInterractor(UserRepo repo) {
        this.repo = repo;
    }

    public User createUser(User user) {
        if (repo.getUserByEmail(user.getEmail()) != null) {
            throw new UserAlreadyExistsException("User with email " + user.getEmail() + " already exists");
        }
        return repo.createUser(user);
    }

    public void deleteUser(User user) {
        repo.deleteUser(user);
    }

    public User getUserByEmail(String email) {
        return repo.getUserByEmail(email);
    }

    public User updateUser(User user) {
        return repo.updateUser(user);
    }
}
