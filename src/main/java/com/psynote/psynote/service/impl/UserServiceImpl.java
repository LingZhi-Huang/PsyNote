package com.psynote.psynote.service.impl;

import com.psynote.psynote.common.ResultCode;
import com.psynote.psynote.dto.request.LoginRequest;
import com.psynote.psynote.dto.request.RegisterRequest;
import com.psynote.psynote.dto.response.LoginResponse;
import com.psynote.psynote.entity.User;
import com.psynote.psynote.exception.BusinessException;
import com.psynote.psynote.mapper.UserMapper;
import com.psynote.psynote.service.UserService;
import com.psynote.psynote.util.IdGenerator;
import com.psynote.psynote.util.JwtUtil;
import com.psynote.psynote.util.Md5Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    
    private final UserMapper userMapper;
    
    @Override
    public LoginResponse login(LoginRequest request) {
        // 查询用户
        User user = userMapper.findByUsername(request.getUsername());
        if (user == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED, "用户名或密码错误");
        }
        
        // 验证密码
        String encryptedPassword = Md5Util.encrypt(request.getPassword());
        if (!encryptedPassword.equals(user.getPassword())) {
            throw new BusinessException(ResultCode.UNAUTHORIZED, "用户名或密码错误");
        }
        
        // 生成Token
        String token = JwtUtil.generateToken(user.getUserId(), user.getUsername());
        
        return LoginResponse.builder()
                .userId(user.getUserId())
                .username(user.getUsername())
                .token(token)
                .build();
    }
    
    @Override
    public void register(RegisterRequest request) {
        // 校验参数
        if (!request.getPassword().equals(request.getConfirmPwd())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "两次密码不一致");
        }
        
        // 检查用户名是否已存在
        User existUser = userMapper.findByUsername(request.getUsername());
        if (existUser != null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "用户名已存在");
        }
        
        // 创建用户
        User user = new User();
        user.setUserId(IdGenerator.generateUserId());
        user.setUsername(request.getUsername());
        user.setPassword(Md5Util.encrypt(request.getPassword()));
        
        userMapper.insert(user);
    }
}
