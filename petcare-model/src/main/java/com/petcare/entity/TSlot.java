package com.petcare.entity;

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
 * 档期（可售最小单元）
 * </p>
 *
 * @author LMHNA
 * @since 2026-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_slot")
public class TSlot implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long groomerId;

    private LocalDate slotDate;

    private LocalTime startTime;

    private LocalTime endTime;

    /**
     * 0可约 1已锁 2已约 3不可用
     */
    private Integer status;

    /**
     * 占用订单
     */
    private Long orderId;

    /**
     * 乐观锁
     */
    private Integer version;

    /**
     * 锁过期时间
     */
    private LocalDateTime lockExpireTime;


}
