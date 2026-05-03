package com.karpenko.shawarmadelivery.domain.repo;

import com.karpenko.shawarmadelivery.domain.model.User;

public interface UserRepo {
    User createUser(User user);
    void deleteUser(User user);
    User getUserByEmail(String email);
    User updateUser(User user);
}
