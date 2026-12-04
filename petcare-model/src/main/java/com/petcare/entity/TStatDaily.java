package com.petcare.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 门店日统计
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_stat_daily")
public class TStatDaily implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "stat_date", type = IdType.AUTO)
    private LocalDate statDate;

    private Integer orderCount;

    private Integer finishCount;

    private Integer cancelCount;

    private BigDecimal gmv;

    private BigDecimal refundAmount;

    private Integer newUserCount;

    private BigDecimal avgOrderAmount;


}
