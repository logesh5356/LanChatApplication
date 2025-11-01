package com.lanchat.serviceimpl;

import com.lanchat.service.OnlineUserService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class OnlineUserServiceImpl implements OnlineUserService {

    // userId -> username
    private final Map<Long, String> onlineUsers = new ConcurrentHashMap<>();

    @Override
    public void addUser(Long userId, String username) {
        onlineUsers.put(userId, username);
    }

    @Override
    public void removeUser(Long userId) {
        onlineUsers.remove(userId);
    }

    @Override
    public List<String> getOnlineUsers() {
        return Collections.unmodifiableList(
                onlineUsers.values().stream().collect(Collectors.toList())
        );
    }
}
