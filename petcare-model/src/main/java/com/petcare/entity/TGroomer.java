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
 * 美容师
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_groomer")
public class TGroomer implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String name;

    private String phone;

    private String avatar;

    /**
     * 1初级 2中级 3高级
     */
    private Integer level;

    /**
     * 技能标签逗号分隔
     */
    private String skills;

    /**
     * 0休息 1可接单 2服务中
     */
    private Integer status;

    private BigDecimal rating;

    private Integer orderCount;

    private BigDecimal homeLng;

    private BigDecimal homeLat;

    private LocalDateTime createTime;


}
