package com.petcare.service.Impl;

import com.petcare.dto.LoginDTO;
import com.petcare.entity.TAdmin;
import com.petcare.errorcode.ErrorCode;
import com.petcare.exception.BizException;
import com.petcare.mapper.TAdminMapper;
import com.petcare.service.ITAdminService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.petcare.utils.BcryptUtils;
import jakarta.annotation.Resource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 管理端账号 服务实现类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-05
 */
@Service
public class TAdminServiceImpl extends ServiceImpl<TAdminMapper, TAdmin> implements ITAdminService {

    @Override
    public TAdmin login(LoginDTO dto) {
        TAdmin admin = query().eq("username", dto.getUsername()).one();
        if (admin == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
        if (admin.getStatus() == 0) {
            throw new BizException(ErrorCode.FORBIDDEN);
        }
        //对密码进行Bcrypt加密
        if (BcryptUtils.encoder().matches(dto.getPassword(), admin.getPasswordHash())) {
            return admin;
        } else {
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
    }
}
