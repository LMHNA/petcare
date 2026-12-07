package com.petcare.service;

import com.petcare.dto.LoginDTO;
import com.petcare.entity.TUser;
import com.baomidou.mybatisplus.spring.service.IService;
import jakarta.validation.Valid;

/**
 * <p>
 * 用户 服务类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
public interface ITUserService extends IService<TUser> {

    TUser findOrCreate(String openid);
}
