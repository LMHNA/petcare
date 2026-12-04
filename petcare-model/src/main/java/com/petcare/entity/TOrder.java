package com.petcare.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 预约单
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_order")
public class TOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String orderNo;

    private Long userId;

    private Long petId;

    private Long addressId;

    private Long groomerId;

    private Long slotId;

    /**
     * 项目原价合计
     */
    private BigDecimal itemAmount;

    /**
     * 优惠合计
     */
    private BigDecimal discountAmount;

    /**
     * 实付
     */
    private BigDecimal payAmount;

    private Long userCouponId;

    /**
     * 10待支付 20待派单 30待服务 40服务中 50已完成 60已取消 70退款中 80售后中
     */
    private Integer status;

    private LocalDate appointDate;

    private LocalTime appointStart;

    private LocalTime appointEnd;

    private String remark;

    private String cancelReason;

    private LocalDateTime createTime;

    private LocalDateTime payTime;

    private LocalDateTime dispatchTime;

    private LocalDateTime startServiceTime;

    private LocalDateTime finishTime;

    private LocalDateTime updateTime;


}
