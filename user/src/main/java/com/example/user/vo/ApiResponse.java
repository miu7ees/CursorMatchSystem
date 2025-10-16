package com.example.user.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T>{
    private int code;
    private String msg;
    private T data;

    public static <T>ApiResponse<T> success(T data){
        return new ApiResponse<T>(200,"success",data);
    }

    public static <T>ApiResponse<T> fail(String msg){
        return new ApiResponse<T>(400,msg,null);
    }
}
