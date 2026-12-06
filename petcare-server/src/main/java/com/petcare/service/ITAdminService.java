package com.petcare.service;

import com.petcare.dto.LoginDTO;
import com.petcare.entity.TAdmin;
import com.baomidou.mybatisplus.spring.service.IService;
import jakarta.validation.Valid;

/**
 * <p>
 * 管理端账号 服务类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-05
 */
public interface ITAdminService extends IService<TAdmin> {

    TAdmin login(@Valid LoginDTO dto);
}
