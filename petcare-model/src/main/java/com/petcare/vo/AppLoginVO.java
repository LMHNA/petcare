package com.petcare.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AppLoginVO {
    private String token;
    private UserVO user;

    @Data
    @Builder
    public static class UserVO {
        private String nickname;
    }
}
