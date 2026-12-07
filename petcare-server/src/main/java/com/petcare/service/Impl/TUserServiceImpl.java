package com.petcare.service.Impl;

import cn.hutool.core.util.IdUtil;
import com.petcare.dto.LoginDTO;
import com.petcare.entity.TUser;
import com.petcare.errorcode.ErrorCode;
import com.petcare.exception.BizException;
import com.petcare.mapper.TUserMapper;
import com.petcare.service.ITUserService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.apache.logging.log4j.util.ProcessIdUtil;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户 服务实现类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Service
public class TUserServiceImpl extends ServiceImpl<TUserMapper, TUser> implements ITUserService {


    @Override
    public TUser findOrCreate(String openid) {
        TUser user = query().eq("openid", openid).one();
        if (user != null) {
            return user;
        }
        user = TUser.builder()
                .id(IdUtil.getSnowflakeNextId())
                .openid(openid)
                .nickname("宠物主人")
                .status(1)
                .build();
        try {
            save(user);
            return user;               // 抢占成功
        } catch (DuplicateKeyException e) {
            // 并发：别人先插进去了，回去查那条
            TUser existed = query().eq("openid", openid).one();
            if (existed != null) return existed;
            throw new BizException(ErrorCode.INTERNAL_SERVER_ERROR);
        }
    }
}
