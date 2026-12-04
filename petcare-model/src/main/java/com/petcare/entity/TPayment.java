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
 * 支付记录
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_payment")
public class TPayment implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long orderId;

    /**
     * 支付流水号
     */
    private String payNo;

    /**
     * 1微信 2余额 3模拟
     */
    private Integer channel;

    private BigDecimal amount;

    /**
     * 0待支付 1成功 2失败 3已退款
     */
    private Integer status;

    /**
     * 渠道交易号
     */
    private String tradeNo;

    private LocalDateTime callbackTime;

    private LocalDateTime createTime;


}
