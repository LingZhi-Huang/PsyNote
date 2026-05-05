package com.psynote.psynote.service;

import com.psynote.psynote.dto.request.LoginRequest;
import com.psynote.psynote.dto.request.RegisterRequest;
import com.psynote.psynote.dto.response.LoginResponse;

/**
 * 用户服务接口
 */
public interface UserService {
    
    /**
     * 用户登录
     */
    LoginResponse login(LoginRequest request);
    
    /**
     * 用户注册
     */
    void register(RegisterRequest request);
}
