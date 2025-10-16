package com.example.user.util;

import io.jsonwebtoken.*;
import java.security.Key;
import java.util.Date;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

public class JwtUtil {
    private static final SecretKey SECRET_KEY=Keys.hmacShaKeyFor("MySuperStrongJwtSecretKey_ChangeThis1234567890".getBytes());
    private static final long EXPIRATION=1000*60*60*24;


    //生成token
    public static String generateToken(Long userId,String role){
        return Jwts.builder()
                .subject(userId.toString())
                .claim("role",role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+EXPIRATION))
                .signWith(SECRET_KEY)
                .compact();
    }

    public static Long getUserId(String token){
        return Long.valueOf(parseToken(token).getSubject());
    }

    public static String getRole(String token){
        return (String) parseToken(token).get("role");
    }

    public static boolean validateToken(String token){
        try{
            parseToken(token);
            return true;
        }catch(JwtException|IllegalArgumentException e){
            return false;
        }
    }

    private static Claims parseToken(String token){
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
