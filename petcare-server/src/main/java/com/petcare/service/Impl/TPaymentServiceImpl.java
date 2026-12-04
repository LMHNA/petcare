package com.petcare.service.Impl;

import com.petcare.entity.TPayment;
import com.petcare.mapper.TPaymentMapper;
import com.petcare.service.ITPaymentService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 支付记录 服务实现类
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Service
public class TPaymentServiceImpl extends ServiceImpl<TPaymentMapper, TPayment> implements ITPaymentService {

}
