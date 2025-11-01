package com.lanchat.serviceimpl;

import com.lanchat.model.User;
import com.lanchat.repository.UserRepository;
import com.lanchat.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User loginOrRegister(String username) {
        return userRepository.findByUsername(username)
                .orElseGet(() -> userRepository.save(new User(null, username, null)));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

}
