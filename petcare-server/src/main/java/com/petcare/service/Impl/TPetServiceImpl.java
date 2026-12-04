package com.petcare.service.Impl;

import com.petcare.entity.TPet;
import com.petcare.mapper.TPetMapper;
import com.petcare.service.ITPetService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 宠物档案 服务实现类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Service
public class TPetServiceImpl extends ServiceImpl<TPetMapper, TPet> implements ITPetService {

}
