package com.psynote.psynote.common;

import lombok.Getter;

/**
 * 响应码枚举
 */
@Getter
public enum ResultCode {
    SUCCESS(200, "请求成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录 / Token 过期"),
    FORBIDDEN(403, "无操作权限"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_ERROR(500, "服务器内部异常"),
    KB_NOT_EXIST(601, "对应知识库不存在"),
    FILE_PARSE_ERROR(602, "文件解析/向量化失败"),
    NO_CONTENT_FOUND(603, "未检索到相关内容");

    private final Integer code;
    private final String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
