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
 * 美容师日统计
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_stat_groomer_daily")
public class TStatGroomerDaily implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "stat_date", type = IdType.AUTO)
    private LocalDate statDate;

    private Long groomerId;

    private Integer orderCount;

    private Integer serviceMinutes;

    private BigDecimal gmv;

    /**
     * 已服务分钟/排班分钟
     */
    private BigDecimal utilizationRate;


}
