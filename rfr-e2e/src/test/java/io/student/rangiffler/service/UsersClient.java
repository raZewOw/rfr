package io.student.rangiffler.service;

import io.student.rangiffler.model.UserJson;

import java.util.Optional;

public interface UsersClient {
    UserJson createUser(String username, String password);

    Optional<UserJson> findUserName(String username);

    void deleteUserIfExists(String username);
}
