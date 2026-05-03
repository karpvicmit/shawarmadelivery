package com.karpenko.shawarmadelivery.data.repoImpls.collectionFramework;

import com.karpenko.shawarmadelivery.domain.model.User;
import com.karpenko.shawarmadelivery.domain.repo.UserRepo;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository("URwAL")
@Primary
public class UserRepoImpl implements UserRepo{

    private final List<User> users = new ArrayList<>();

    @Override
    public User createUser(User user) {
        users.add(user);
        return user;
    }

    @Override
    public void deleteUser(User user) {
        users.remove(user);
    }

    @Override
    public User getUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }

    @Override
    public User updateUser(User user) {
        int index = users.indexOf(user);
        if (index != -1){
            users.set(index, user);
        }
        return user;
    }
}
