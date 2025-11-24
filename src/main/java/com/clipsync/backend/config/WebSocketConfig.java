package com.clipsync.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // This is the URL the frontend will use to connect
        // setAllowedOriginPatterns("*") allows connection from phone/laptop
        registry.addEndpoint("/ws").setAllowedOriginPatterns("*").withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Messages sent to "/topic" will be broadcast to everyone
        registry.enableSimpleBroker("/topic");
        // Messages sent to "/app" are for the server to handle
        registry.setApplicationDestinationPrefixes("/app");
    }
    
    @Override
    public void configureWebSocketTransport(org.springframework.web.socket.config.annotation.WebSocketTransportRegistration registration) {
        registration.setMessageSizeLimit(50 * 1024 * 1024); // 50MB Limit
        registration.setSendTimeLimit(20 * 10000);
        registration.setSendBufferSizeLimit(50 * 1024 * 1024);
    }
}