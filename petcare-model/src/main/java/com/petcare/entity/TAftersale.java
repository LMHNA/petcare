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
 * 售后工单
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_aftersale")
public class TAftersale implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long orderId;

    private Long userId;

    /**
     * 1退款 2投诉
     */
    private Integer type;

    private String reason;

    /**
     * 逗号分隔
     */
    private String images;

    private BigDecimal amount;

    /**
     * 0待处理 1通过 2驳回
     */
    private Integer status;

    private String handleRemark;

    private LocalDateTime handleTime;

    private LocalDateTime createTime;


}
