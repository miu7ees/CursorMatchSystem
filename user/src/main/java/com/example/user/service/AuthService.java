package com.example.user.service;

import com.example.user.dto.LoginOrSignupDTO;
import com.example.user.entity.User;
import com.example.user.repository.AuthRepository;
import com.example.user.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private AuthRepository authRepository;

    private final ChatQueueService chatQueueService;
    public AuthService(ChatQueueService chatQueueService) {this.chatQueueService = chatQueueService;}

    private User FindUser(LoginOrSignupDTO dto){
        //选择账号登陆
        if(dto.getAccount()!=null&&!dto.getAccount().isEmpty()) {
            return authRepository.findByAccount(dto.getAccount()).orElseThrow(() -> new RuntimeException("账号不存在"));
        }
        //选择邮件登录
        if(dto.getEmail()!=null&&!dto.getEmail().isEmpty()) {
            return authRepository.findByEmail(dto.getEmail()).orElseThrow(() -> new RuntimeException("账号不存在"));
        }
        // 选择电话登录
        if(dto.getTelephone()!=null&&!dto.getTelephone().isEmpty()) {
            return authRepository.findByTelephone(dto.getTelephone()).orElseThrow(() -> new RuntimeException("账号不存在"));
        }
            throw new RuntimeException("登陆信息不完整");
    }

    public Map<String,String> login(LoginOrSignupDTO dto){

       User user=FindUser(dto);
       if(!user.getPassword().equals(dto.getPassword())){
           throw new RuntimeException("密码错误");
       }

       String token = JwtUtil.generateToken(user.getId(),user.getRole().name());
       Map<String,String>result=new HashMap<>();

       result.put("token",token);
       result.put("role",user.getRole().name());
       result.put("id",user.getId().toString());

       if(user.getAccount()!=null)result.put("account",user.getAccount());
       if(user.getEmail()!=null)result.put("email",user.getEmail());
       if(user.getTelephone()!=null)result.put("telephone",user.getTelephone());

       chatQueueService.registerUser(user.getId());

       return result;
    }

    public Map<String,String> signup(LoginOrSignupDTO dto){
        //注册相当于save，返回后跳转到登陆页面登陆，依旧是三种注册方式
        if(dto.getAccount()!=null){
            if(authRepository.findByAccount(dto.getAccount()).isEmpty()){
                User user=new User();
                user.setAccount(dto.getAccount());
                user.setPassword(dto.getPassword());
                user.setRole(dto.getRole());
                if (dto.getEmail() != null && !dto.getEmail().isEmpty()) {
                    if (authRepository.findByEmail(dto.getEmail()).isPresent()) {
                        throw new RuntimeException("该邮箱账号已存在");
                    }
                    user.setEmail(dto.getEmail());
                }else user.setEmail(null);
                if (dto.getTelephone() != null && !dto.getTelephone().isEmpty()) {
                    if (authRepository.findByTelephone(dto.getTelephone()).isPresent()) {
                        throw new RuntimeException("该电话账号已存在");
                    }
                    user.setTelephone(dto.getTelephone());
                }else user.setTelephone(null);

                authRepository.save(user);
                Map<String,String>result=new HashMap<>();
                result.put("message","注册成功");
                result.put("Account",user.getAccount());
                return result;

            }
            else{
                throw new RuntimeException("账号已存在");
            }
        }
        else{
            throw new RuntimeException("账号不能为空");
        }

    }
}
