package com.petcare.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 优惠券模板
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_coupon")
public class TCoupon implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String name;

    /**
     * 1满减 2折扣
     */
    private Integer type;

    private BigDecimal amount;

    /**
     * 门槛
     */
    private BigDecimal threshold;

    /**
     * 发行量
     */
    private Integer total;

    /**
     * 剩余量（DB侧，Redis为准）
     */
    private Integer stock;

    /**
     * 每人限领
     */
    private Integer perLimit;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    /**
     * 0未上架 1已上架 2结束
     */
    private Integer status;


}
