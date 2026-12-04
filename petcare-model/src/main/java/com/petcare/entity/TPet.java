package com.petcare.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 宠物档案
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_pet")
public class TPet implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 归属用户
     */
    private Long userId;

    /**
     * 宠物名
     */
    private String name;

    /**
     * 1犬 2猫 3其他
     */
    private Integer species;

    /**
     * 品种
     */
    private String breed;

    /**
     * 体重kg，参与计价
     */
    private BigDecimal weight;

    /**
     * 1短毛 2中长毛 3长毛 4双层毛
     */
    private Integer hairType;

    /**
     * 生日
     */
    private LocalDate birthday;

    /**
     * 0未知 1公 2母
     */
    private Integer gender;

    /**
     * 0否 1是
     */
    private Integer sterilized;

    /**
     * 最近疫苗日期
     */
    private LocalDate vaccineDate;

    private String avatar;

    /**
     * 性格备注
     */
    private String note;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;


}
