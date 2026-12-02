package com.petcare.result;

import com.petcare.errorcode.ErrorCode;
import com.petcare.exception.BizException;
import lombok.Data;
import org.slf4j.MDC;

import java.io.Serializable;

@Data
public class Result<T> implements Serializable {
    private int code;
    private String msg;
    private T data;
    private String traceId;

    public static <T> Result<T> ok() {
        Result<T> result = new Result<>();
        result.code = ErrorCode.SUCCESS.getCode();
        result.msg = ErrorCode.SUCCESS.getMessage();
        fillTraceId(result);
        return result;
    }

    public static <T> Result<T> ok(T object) {
        Result<T> result = new Result<>();
        result.code = ErrorCode.SUCCESS.getCode();
        result.msg = ErrorCode.SUCCESS.getMessage();
        result.data = object;
        fillTraceId(result);
        return result;
    }

    public static <T> Result<T> fail(ErrorCode e) {
        Result<T> result = new Result<>();
        result.code = e.getCode();
        result.msg = e.getMessage();
        fillTraceId(result);
        return result;
    }

    public static <T> Result<T> fail(int code, String msg) {
        Result<T> result = new Result<>();
        result.code = code;
        result.msg = msg;
        fillTraceId(result);
        return result;
    }

    private static void fillTraceId(Result<?> r) {
        r.traceId = MDC.get("traceId");
    }

    public static <T> Result<T> fail(BizException e) {
        return fail(e.getCode(), e.getMsg());
    }

}
