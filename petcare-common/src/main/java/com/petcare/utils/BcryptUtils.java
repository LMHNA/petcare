package com.petcare.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class BcryptUtils {                      // 删 @Component
    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder(10);

    public static BCryptPasswordEncoder encoder() {
        return ENCODER;                          // 静态常量，只 new 一次
    }
}

