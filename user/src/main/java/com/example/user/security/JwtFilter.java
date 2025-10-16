package com.example.user.security;

import com.example.user.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

public class JwtFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)throws ServletException, IOException {
    String authHeader=request.getHeader("Authorization");

    String path=request.getServletPath();
    if(path.equals("/teacher/recommend")||path.equals("/student/recommend")||path.startsWith("/auth/")){
        filterChain.doFilter(request,response);
        return;
    }
        if (path.startsWith("/ws-chat")) {
            filterChain.doFilter(request, response);
            return;
        }

    if(authHeader!=null && authHeader.startsWith("Bearer ")){
        String token=authHeader.substring(7);
        if(JwtUtil.validateToken(token)){
            Long userId=JwtUtil.getUserId(token);
            String role= JwtUtil.getRole(token);
            System.out.println(role);

            UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(
                    userId,
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_"+role))
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
    }
    filterChain.doFilter(request,response);
    }
}
