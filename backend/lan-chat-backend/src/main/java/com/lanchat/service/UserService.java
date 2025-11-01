package com.lanchat.service;

import com.lanchat.model.User;
import java.util.List;

public interface UserService {
    User loginOrRegister(String username);
    List<User> getAllUsers();
    User getUserById(Long id);

}
