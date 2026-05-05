package com.psynote.psynote.dto.request;

import lombok.Data;

/**
 * 用户注册请求
 */
@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String confirmPwd;
}
