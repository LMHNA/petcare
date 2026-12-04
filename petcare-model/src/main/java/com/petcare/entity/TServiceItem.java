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
 * 服务项目
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_service_item")
public class TServiceItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long categoryId;

    private String name;

    /**
     * 卖点短句
     */
    private String subtitle;

    private String cover;

    private String description;

    /**
     * 基础价
     */
    private BigDecimal basePrice;

    /**
     * 服务时长，决定占用档期数
     */
    private Integer durationMin;

    /**
     * 0下架 1上架
     */
    private Integer status;

    private Integer sort;

    private LocalDateTime createTime;


}
