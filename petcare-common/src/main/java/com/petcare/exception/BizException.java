package com.petcare.exception;

import com.petcare.errorcode.ErrorCode;
import lombok.Getter;

@Getter
public class BizException extends RuntimeException {
    private int code;
    private String msg;

    public BizException(ErrorCode e) {
        this.code = e.getCode();
        this.msg = e.getMessage();
    }

    public BizException(ErrorCode e, String detail) {
        this.code = e.getCode();
        this.msg = detail;
    }
}
