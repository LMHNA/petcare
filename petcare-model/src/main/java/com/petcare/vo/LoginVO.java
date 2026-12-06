package com.petcare.vo;

import lombok.Builder;
import lombok.Data;

// LoginVO.java
@Data
@Builder
public class LoginVO {
    private String token;
    private AdminVO admin;

    @Data
    @Builder
    public static class AdminVO {
        private String nickname;
    }
}
