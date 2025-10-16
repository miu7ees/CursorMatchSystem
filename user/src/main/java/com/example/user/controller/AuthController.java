package com.example.user.controller;


import com.example.user.dto.LoginOrSignupDTO;
import com.example.user.service.AuthService;
import com.example.user.vo.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ApiResponse<Map<String,String>> login(@RequestBody LoginOrSignupDTO dto){
        try{
            Map<String,String> result=authService.login(dto);
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }

    @PostMapping("/signup")
    public ApiResponse<Map<String,String>> signup(@RequestBody LoginOrSignupDTO dto){
        try{
            Map<String,String> result=authService.signup(dto);
            return ApiResponse.success(result);
        }catch(Exception e){
            return ApiResponse.fail(e.getMessage());
        }
    }
}
