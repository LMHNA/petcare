package com.petcare.service.Impl;

import com.petcare.dto.LoginDTO;
import com.petcare.entity.TUser;
import com.petcare.mapper.TUserMapper;
import com.petcare.service.ITUserService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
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


}
