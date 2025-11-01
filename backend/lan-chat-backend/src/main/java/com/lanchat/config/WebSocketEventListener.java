package com.lanchat.config;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import com.lanchat.service.OnlineUserService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WebSocketEventListener {

    private final OnlineUserService onlineUserService;

    @EventListener
    public void handleWebSocketConnectListener(SessionConnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String username = accessor.getFirstNativeHeader("username");
        String userIdString = accessor.getFirstNativeHeader("userId");

        if (userIdString != null) {
            Long userId = Long.parseLong(userIdString);
            accessor.getSessionAttributes().put("userId", userIdString); // Store userId in session attributes
            onlineUserService.addUser(userId, username);
        } else {
            // Handle missing userId, maybe log warning
        }
    }

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String userIdString = (String) accessor.getSessionAttributes().get("userId");

        if (userIdString != null) {
            Long userId = Long.parseLong(userIdString);
            onlineUserService.removeUser(userId);
        } else {
            // Handle missing userId, maybe log warning
        }
    }

}


/*FOR ADDING A USER IN THE WEBSOCKET CONNECTION 
 * @EventListener → Marks this method to listen for Spring WebSocket events.

SessionConnectEvent → Triggered when a client connects to your WebSocket/STOMP endpoint.

StompHeaderAccessor.wrap(event.getMessage()) → Allows you to read headers sent by the client (like username and userId).

Extracts:

username

userId

Calls onlineUserService.addUser(userId, username) → marks the user as online in the backend.
 * */


/*  FOR REMOVING USER FROM THE CONNECTION 
 * SessionDisconnectEvent → Triggered when a client disconnects (either closes the tab, loses connection, or logs out).

Extracts userId from the STOMP headers.

Calls onlineUserService.removeUser(userId) → removes the user from the online users list.
 * */
