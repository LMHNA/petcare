package com.petcare.client;

import lombok.Data;

@Data
public class WxSessionVO {
    private String openid;
    private String session_key;
    private String unionid;
    private Integer errcode;   // 非 0 表示失败
    private String errmsg;
}
