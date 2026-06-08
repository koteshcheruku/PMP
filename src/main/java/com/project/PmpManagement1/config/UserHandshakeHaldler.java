package com.project.PmpManagement1.config;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.support.DefaultHandshakeHandler;

import java.security.Principal;
import java.util.Map;

public class UserHandshakeHaldler extends DefaultHandshakeHandler {
    @Override
    protected Principal determineUser(
            ServerHttpRequest request,
            WebSocketHandler wnHandler,
            Map<String,Object> attributes){
        if(request instanceof ServletServerHttpRequest servletRequest){
            HttpSession session = servletRequest.getServletRequest().getSession();
            String username = session.getAttribute("username").toString();

            return () -> username;
        }
        return null;
    }
}
