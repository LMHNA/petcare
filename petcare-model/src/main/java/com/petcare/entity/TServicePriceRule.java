package com.petcare.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 按体格毛量计价规则
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_service_price_rule")
public class TServicePriceRule implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long itemId;

    /**
     * 体重下限，左闭
     */
    private BigDecimal minWeight;

    /**
     * 体重上限，右开
     */
    private BigDecimal maxWeight;

    /**
     * 0不限
     */
    private Integer hairType;

    /**
     * 加价，可为负
     */
    private BigDecimal extraPrice;


}
