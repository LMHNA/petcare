package com.petcare.errorcode;

import lombok.Getter;

/**
 * 全局统一状态码/错误码枚举
 */
@Getter
public enum ErrorCode {

    // 2xx 成功
    SUCCESS(200, "成功"),

    // 4xx 客户端错误
    BAD_REQUEST(400, "参数错误/业务校验失败"),
    UNAUTHORIZED(401, "未登录或 token 失效"),
    FORBIDDEN(403, "无权访问"),
    NOT_FOUND(404, "资源不存在"),
    CONFLICT(409, "资源冲突（如档期已被占）"),
    TOO_MANY_REQUESTS(429, "请求过于频繁（限流）"),

    // 5xx 服务端错误
    INTERNAL_SERVER_ERROR(500, "服务端异常");

    // 状态码
    private final Integer code;
    // 提示信息
    private final String message;

    // 构造方法
    ErrorCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

}