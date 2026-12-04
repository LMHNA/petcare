package com.petcare.service.Impl;

import com.petcare.entity.TOrder;
import com.petcare.mapper.TOrderMapper;
import com.petcare.service.ITOrderService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 预约单 服务实现类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Service
public class TOrderServiceImpl extends ServiceImpl<TOrderMapper, TOrder> implements ITOrderService {

}
