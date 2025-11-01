package com.lanchat.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface OnlineUserService {
    void addUser(Long userId, String username);
    void removeUser(Long userId);
    List<String> getOnlineUsers();
}
