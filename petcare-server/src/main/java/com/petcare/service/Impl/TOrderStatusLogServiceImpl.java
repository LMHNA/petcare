package com.petcare.service.Impl;

import com.petcare.entity.TOrderStatusLog;
import com.petcare.mapper.TOrderStatusLogMapper;
import com.petcare.service.ITOrderStatusLogService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 订单状态流水 服务实现类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Service
public class TOrderStatusLogServiceImpl extends ServiceImpl<TOrderStatusLogMapper, TOrderStatusLog> implements ITOrderStatusLogService {

}
