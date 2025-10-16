package com.example.user.config;

import com.example.user.chat.mq.SpringContextHolder;
import com.example.user.service.ChatQueueService;
import com.example.user.util.JwtUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import java.security.Principal;
import java.util.Collections;

import static com.example.user.util.JwtUtil.validateToken;

@Configuration
@EnableWebSocketMessageBroker//开启基于代理的WebSocket消息功能
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{


    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry){
        //.withSockJS()
        registry.addEndpoint("/ws-chat").setAllowedOriginPatterns("*");//前端连接点
        registry.addEndpoint("/ws").setAllowedOriginPatterns("*").withSockJS();
    }
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry){
        //前缀为/app的消息路由到@MessageMapping方法
        registry.setApplicationDestinationPrefixes("/app");//前端发消息必须加/app
        //前缀为/queue或/topic的消息会发给消息代理（SimpMessageingTemplate)
        registry.enableSimpleBroker("/queue","/topic");//服务端推送的前缀
        registry.setUserDestinationPrefix("/user");

    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration){
        registration.interceptors(new ChannelInterceptor(){
            @Override
            public Message<?> preSend(Message<?> message, MessageChannel channel){
                StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);


                ChatQueueService chatQueueService= SpringContextHolder.getBean(ChatQueueService.class);


                if(StompCommand.CONNECT.equals(accessor.getCommand())){
                    String token=accessor.getFirstNativeHeader("Authorization");
                    if(token==null||!validateToken(token)){//jwtutil
                        return null;
                    }

                    Long userId= JwtUtil.getUserId(token);
                    String role=JwtUtil.getRole(token);


                    UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(userId.toString(),null, Collections.emptyList());
                    accessor.setUser(authentication);
                    chatQueueService.registerUser(userId);


                    System.out.println("✅ WebSocket CONNECT: PrincipalName=" + authentication.getName());

                }
                if(StompCommand.DISCONNECT.equals(accessor.getCommand())){
                    Principal user=accessor.getUser();
                    if(user!=null){
                        Long userId=Long.valueOf(user.getName());
                        chatQueueService.unregisterUser(userId);
                    }
                }
                return message;
            }
        });
    }

}
