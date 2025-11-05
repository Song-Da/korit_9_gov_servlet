package com.korit.servlet_study.ch03;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class UserRepository {
    private static UserRepository instance;
    private List<User> users;
    private Long autoId = 0l;

    private UserRepository() {
        users = new ArrayList<>();
    }

    public static UserRepository getInstance() {
        if (Objects.isNull(instance)) {
            instance = new UserRepository();
        }
        return instance;
    }

    public void insert(User user) {
        user.setId(++autoId);
        users.add(user);
    }

    public User findByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseGet(() -> null);
    }

    public User findByUsernameNonOptional(String username) {
        List<User> foundUsers = users.stream()
                .filter(user -> user.getUsername().equals(username))
                .toList();
        if (foundUsers.isEmpty()) {
            return null;
        }
        return foundUsers.get(0);
    }

    public List<User> findAll() {
        return users;
    }

}

/**
 * Optional 은 다 반복을 돌리면서 걸러내는 것.
 * 있을 수도 있고 없을 수도 있음. null 일 수도 값이 있을 수도.
 * get 이라는 게 문제인 게
 *
 * orElse 찾은 유저 객체가 있으면 그걸 주고 orElse 는 그게 아니면 매개변수로 넣은 걸 즉, 대체품을 가져와서 넣어준다.
 *
 *
 *
 */