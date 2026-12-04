-- =============================================================
-- V1 初始化表结构 + 基础数据
-- Flyway 迁移脚本，由应用启动时自动执行
-- 约定：表名全小写（Linux 服务器 lower_case_table_names=0，大小写敏感）
-- =============================================================

-- ------------------------------------------------------------
-- 一、用户与宠物
-- ------------------------------------------------------------

CREATE TABLE t_user (
    id          BIGINT       NOT NULL COMMENT '主键',
    openid      VARCHAR(64)  NOT NULL COMMENT '小程序openid',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    nickname    VARCHAR(32)  DEFAULT NULL COMMENT '昵称',
    avatar      VARCHAR(255) DEFAULT NULL COMMENT '头像',
    status      TINYINT      NOT NULL DEFAULT 1 COMMENT '0禁用 1正常',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_openid (openid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户';

CREATE TABLE t_pet (
    id           BIGINT       NOT NULL COMMENT '主键',
    user_id      BIGINT       NOT NULL COMMENT '归属用户',
    name         VARCHAR(32)  NOT NULL COMMENT '宠物名',
    species      TINYINT      NOT NULL DEFAULT 1 COMMENT '1犬 2猫 3其他',
    breed        VARCHAR(32)  DEFAULT NULL COMMENT '品种',
    weight       DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '体重kg，参与计价',
    hair_type    TINYINT      NOT NULL DEFAULT 1 COMMENT '1短毛 2中长毛 3长毛 4双层毛',
    birthday     DATE         DEFAULT NULL COMMENT '生日',
    gender       TINYINT      NOT NULL DEFAULT 0 COMMENT '0未知 1公 2母',
    sterilized   TINYINT      NOT NULL DEFAULT 0 COMMENT '0否 1是',
    vaccine_date DATE         DEFAULT NULL COMMENT '最近疫苗日期',
    avatar       VARCHAR(255) DEFAULT NULL,
    note         VARCHAR(500) DEFAULT NULL COMMENT '性格备注',
    create_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='宠物档案';

CREATE TABLE t_address (
    id          BIGINT        NOT NULL,
    user_id     BIGINT        NOT NULL,
    contact     VARCHAR(32)   NOT NULL COMMENT '联系人',
    phone       VARCHAR(20)   NOT NULL,
    province    VARCHAR(32)   DEFAULT NULL,
    city        VARCHAR(32)   DEFAULT NULL,
    district    VARCHAR(32)   DEFAULT NULL,
    detail      VARCHAR(255)  NOT NULL COMMENT '详细地址',
    lng         DECIMAL(10,6) DEFAULT NULL COMMENT '经度',
    lat         DECIMAL(10,6) DEFAULT NULL COMMENT '纬度',
    is_default  TINYINT       NOT NULL DEFAULT 0,
    create_time DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='上门地址';

-- ------------------------------------------------------------
-- 二、服务与计价
-- ------------------------------------------------------------

CREATE TABLE t_service_category (
    id     BIGINT      NOT NULL,
    name   VARCHAR(32) NOT NULL,
    sort   INT         NOT NULL DEFAULT 0,
    status TINYINT     NOT NULL DEFAULT 1 COMMENT '0隐藏 1显示',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='服务分类';

CREATE TABLE t_service_item (
    id           BIGINT        NOT NULL,
    category_id  BIGINT        NOT NULL,
    name         VARCHAR(64)   NOT NULL,
    subtitle     VARCHAR(128)  DEFAULT NULL COMMENT '卖点短句',
    cover        VARCHAR(255)  DEFAULT NULL,
    description  TEXT,
    base_price   DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '基础价',
    duration_min INT           NOT NULL DEFAULT 60 COMMENT '服务时长，决定占用档期数',
    status       TINYINT       NOT NULL DEFAULT 1 COMMENT '0下架 1上架',
    sort         INT           NOT NULL DEFAULT 0,
    create_time  DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_category (category_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='服务项目';

CREATE TABLE t_service_price_rule (
    id          BIGINT        NOT NULL,
    item_id     BIGINT        NOT NULL,
    min_weight  DECIMAL(5,2)  NOT NULL DEFAULT 0 COMMENT '体重下限，左闭',
    max_weight  DECIMAL(5,2)  NOT NULL DEFAULT 999 COMMENT '体重上限，右开',
    hair_type   TINYINT       NOT NULL DEFAULT 0 COMMENT '0不限',
    extra_price DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '加价，可为负',
    PRIMARY KEY (id),
    KEY idx_item (item_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='按体格毛量计价规则';

CREATE TABLE t_package (
    id             BIGINT        NOT NULL,
    name           VARCHAR(64)   NOT NULL,
    price          DECIMAL(10,2) NOT NULL,
    original_price DECIMAL(10,2) NOT NULL DEFAULT 0,
    description    VARCHAR(500)  DEFAULT NULL,
    status         TINYINT       NOT NULL DEFAULT 1,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='套餐';

CREATE TABLE t_package_item (
    id         BIGINT NOT NULL,
    package_id BIGINT NOT NULL,
    item_id    BIGINT NOT NULL,
    quantity   INT    NOT NULL DEFAULT 1,
    PRIMARY KEY (id),
    KEY idx_package (package_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='套餐明细';

-- ------------------------------------------------------------
-- 三、美容师与档期
-- ------------------------------------------------------------

CREATE TABLE t_groomer (
    id          BIGINT        NOT NULL,
    name        VARCHAR(32)   NOT NULL,
    phone       VARCHAR(20)   NOT NULL,
    avatar      VARCHAR(255)  DEFAULT NULL,
    level       TINYINT       NOT NULL DEFAULT 1 COMMENT '1初级 2中级 3高级',
    skills      VARCHAR(255)  DEFAULT NULL COMMENT '技能标签逗号分隔',
    status      TINYINT       NOT NULL DEFAULT 1 COMMENT '0休息 1可接单 2服务中',
    rating      DECIMAL(2,1)  NOT NULL DEFAULT 5.0,
    order_count INT           NOT NULL DEFAULT 0,
    home_lng    DECIMAL(10,6) DEFAULT NULL,
    home_lat    DECIMAL(10,6) DEFAULT NULL,
    create_time DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_phone (phone)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='美容师';

CREATE TABLE t_groomer_schedule (
    id         BIGINT  NOT NULL,
    groomer_id BIGINT  NOT NULL,
    work_date  DATE    NOT NULL,
    start_time TIME    NOT NULL,
    end_time   TIME    NOT NULL,
    status     TINYINT NOT NULL DEFAULT 1 COMMENT '0作废 1有效',
    PRIMARY KEY (id),
    UNIQUE KEY uk_groomer_date (groomer_id, work_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='班次（粗粒度排班）';

CREATE TABLE t_slot (
    id               BIGINT   NOT NULL,
    groomer_id       BIGINT   NOT NULL,
    slot_date        DATE     NOT NULL,
    start_time       TIME     NOT NULL,
    end_time         TIME     NOT NULL,
    status           TINYINT  NOT NULL DEFAULT 0 COMMENT '0可约 1已锁 2已约 3不可用',
    order_id         BIGINT   DEFAULT NULL COMMENT '占用订单',
    version          INT      NOT NULL DEFAULT 0 COMMENT '乐观锁',
    lock_expire_time DATETIME DEFAULT NULL COMMENT '锁过期时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_slot (groomer_id, slot_date, start_time),
    KEY idx_date_status (slot_date, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='档期（可售最小单元）';

-- ------------------------------------------------------------
-- 四、订单
-- ------------------------------------------------------------

CREATE TABLE t_order (
    id                 BIGINT        NOT NULL,
    order_no           VARCHAR(32)   NOT NULL,
    user_id            BIGINT        NOT NULL,
    pet_id             BIGINT        NOT NULL,
    address_id         BIGINT        NOT NULL,
    groomer_id         BIGINT        DEFAULT NULL,
    slot_id            BIGINT        NOT NULL,
    item_amount        DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '项目原价合计',
    discount_amount    DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '优惠合计',
    pay_amount         DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '实付',
    user_coupon_id     BIGINT        DEFAULT NULL,
    status             TINYINT       NOT NULL DEFAULT 10 COMMENT '10待支付 20待派单 30待服务 40服务中 50已完成 60已取消 70退款中 80售后中',
    appoint_date       DATE          NOT NULL,
    appoint_start      TIME          NOT NULL,
    appoint_end        TIME          NOT NULL,
    remark             VARCHAR(255)  DEFAULT NULL,
    cancel_reason      VARCHAR(255)  DEFAULT NULL,
    create_time        DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    pay_time           DATETIME      DEFAULT NULL,
    dispatch_time      DATETIME      DEFAULT NULL,
    start_service_time DATETIME      DEFAULT NULL,
    finish_time        DATETIME      DEFAULT NULL,
    update_time        DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_order_no (order_no),
    KEY idx_user_status (user_id, status),
    KEY idx_groomer_date (groomer_id, appoint_date),
    KEY idx_status_create (status, create_time),
    KEY idx_appoint_date (appoint_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='预约单';

CREATE TABLE t_order_item (
    id         BIGINT        NOT NULL,
    order_id   BIGINT        NOT NULL,
    item_id    BIGINT        NOT NULL,
    package_id BIGINT        DEFAULT NULL COMMENT '来自套餐时记录',
    item_name  VARCHAR(64)   NOT NULL COMMENT '快照',
    price      DECIMAL(10,2) NOT NULL COMMENT '快照单价',
    quantity   INT           NOT NULL DEFAULT 1,
    PRIMARY KEY (id),
    KEY idx_order (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单明细';

CREATE TABLE t_order_status_log (
    id            BIGINT       NOT NULL,
    order_id      BIGINT       NOT NULL,
    from_status   TINYINT      NOT NULL,
    to_status     TINYINT      NOT NULL,
    operator_type TINYINT      NOT NULL COMMENT '1用户 2美容师 3系统 4管理员',
    operator_id   BIGINT       DEFAULT NULL,
    remark        VARCHAR(255) DEFAULT NULL,
    create_time   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_order (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单状态流水';

-- ------------------------------------------------------------
-- 五、支付与售后
-- ------------------------------------------------------------

CREATE TABLE t_payment (
    id            BIGINT        NOT NULL,
    order_id      BIGINT        NOT NULL,
    pay_no        VARCHAR(32)   NOT NULL COMMENT '支付流水号',
    channel       TINYINT       NOT NULL DEFAULT 1 COMMENT '1微信 2余额 3模拟',
    amount        DECIMAL(10,2) NOT NULL,
    status        TINYINT       NOT NULL DEFAULT 0 COMMENT '0待支付 1成功 2失败 3已退款',
    trade_no      VARCHAR(64)   DEFAULT NULL COMMENT '渠道交易号',
    callback_time DATETIME      DEFAULT NULL,
    create_time   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_pay_no (pay_no),
    KEY idx_order (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='支付记录';

CREATE TABLE t_aftersale (
    id            BIGINT        NOT NULL,
    order_id      BIGINT        NOT NULL,
    user_id       BIGINT        NOT NULL,
    type          TINYINT       NOT NULL DEFAULT 1 COMMENT '1退款 2投诉',
    reason        VARCHAR(500)  NOT NULL,
    images        VARCHAR(1000) DEFAULT NULL COMMENT '逗号分隔',
    amount        DECIMAL(10,2) NOT NULL DEFAULT 0,
    status        TINYINT       NOT NULL DEFAULT 0 COMMENT '0待处理 1通过 2驳回',
    handle_remark VARCHAR(500)  DEFAULT NULL,
    handle_time   DATETIME      DEFAULT NULL,
    create_time   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_order (order_id),
    KEY idx_status (status, create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='售后工单';

-- ------------------------------------------------------------
-- 六、营销
-- ------------------------------------------------------------

CREATE TABLE t_coupon (
    id         BIGINT        NOT NULL,
    name       VARCHAR(64)   NOT NULL,
    type       TINYINT       NOT NULL DEFAULT 1 COMMENT '1满减 2折扣',
    amount     DECIMAL(10,2) NOT NULL DEFAULT 0,
    threshold  DECIMAL(10,2) NOT NULL DEFAULT 0 COMMENT '门槛',
    total      INT           NOT NULL DEFAULT 0 COMMENT '发行量',
    stock      INT           NOT NULL DEFAULT 0 COMMENT '剩余量（DB侧，Redis为准）',
    per_limit  INT           NOT NULL DEFAULT 1 COMMENT '每人限领',
    start_time DATETIME      NOT NULL,
    end_time   DATETIME      NOT NULL,
    status     TINYINT       NOT NULL DEFAULT 0 COMMENT '0未上架 1已上架 2结束',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='优惠券模板';

CREATE TABLE t_user_coupon (
    id           BIGINT   NOT NULL,
    user_id      BIGINT   NOT NULL,
    coupon_id    BIGINT   NOT NULL,
    status       TINYINT  NOT NULL DEFAULT 0 COMMENT '0未用 1已用 2过期',
    order_id     BIGINT   DEFAULT NULL,
    receive_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expire_time  DATETIME NOT NULL,
    use_time     DATETIME DEFAULT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_coupon (user_id, coupon_id),
    KEY idx_user_status (user_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户券';

-- ------------------------------------------------------------
-- 七、统计
-- ------------------------------------------------------------

CREATE TABLE t_stat_daily (
    stat_date        DATE          NOT NULL,
    order_count      INT           NOT NULL DEFAULT 0,
    finish_count     INT           NOT NULL DEFAULT 0,
    cancel_count     INT           NOT NULL DEFAULT 0,
    gmv              DECIMAL(12,2) NOT NULL DEFAULT 0,
    refund_amount    DECIMAL(12,2) NOT NULL DEFAULT 0,
    new_user_count   INT           NOT NULL DEFAULT 0,
    avg_order_amount DECIMAL(10,2) NOT NULL DEFAULT 0,
    PRIMARY KEY (stat_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='门店日统计';

CREATE TABLE t_stat_groomer_daily (
    stat_date        DATE          NOT NULL,
    groomer_id       BIGINT        NOT NULL,
    order_count      INT           NOT NULL DEFAULT 0,
    service_minutes  INT           NOT NULL DEFAULT 0,
    gmv              DECIMAL(12,2) NOT NULL DEFAULT 0,
    utilization_rate DECIMAL(5,2)  NOT NULL DEFAULT 0 COMMENT '已服务分钟/排班分钟',
    PRIMARY KEY (stat_date, groomer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='美容师日统计';

-- ------------------------------------------------------------
-- 八、初始化数据
-- ------------------------------------------------------------

INSERT INTO t_service_category (id, name, sort) VALUES
(1, '洗护美容', 1), (2, '健康护理', 2), (3, '特色服务', 3);

INSERT INTO t_service_item (id, category_id, name, subtitle, base_price, duration_min, sort) VALUES
(1, 1, '基础洗护', '深层清洁 + 吹干 + 基础梳理', 128.00, 60, 1),
(2, 1, '精致造型剪', '洗护 + 全身修剪 + 造型', 188.00, 90, 2),
(3, 2, '指甲修剪', '含指甲打磨与足底毛清理', 39.00, 30, 1),
(4, 2, '耳道清洁', '检查 + 清洁 + 上药', 49.00, 30, 2),
(5, 3, 'SPA 药浴', '草本药浴，舒缓皮肤问题', 258.00, 90, 1);

INSERT INTO t_service_price_rule (id, item_id, min_weight, max_weight, hair_type, extra_price) VALUES
(1, 1, 0, 10, 0, 0.00),
(2, 1, 10, 25, 0, 40.00),
(3, 1, 25, 999, 0, 80.00),
(4, 1, 0, 999, 3, 40.00),
(5, 2, 0, 10, 0, 0.00),
(6, 2, 10, 25, 0, 60.00),
(7, 2, 25, 999, 0, 120.00),
(8, 2, 0, 999, 3, 50.00);

INSERT INTO t_package (id, name, price, original_price, description) VALUES
(1, '新客体验套餐', 168.00, 217.00, '基础洗护 + 指甲修剪 + 耳道清洁');

INSERT INTO t_package_item (id, package_id, item_id, quantity) VALUES
(1, 1, 1, 1), (2, 1, 3, 1), (3, 1, 4, 1);

INSERT INTO t_groomer (id, name, phone, level, skills, rating, home_lng, home_lat) VALUES
(1, '张小雨', '13800000001', 3, 'bath,trim,spa', 4.9, 116.397428, 39.909230),
(2, '李文浩', '13800000002', 2, 'bath,trim', 4.7, 116.407428, 39.919230),
(3, '王思琪', '13800000003', 3, 'bath,spa,cat', 4.8, 116.387428, 39.899230);

INSERT INTO t_coupon (id, name, type, amount, threshold, total, stock, per_limit, start_time, end_time, status) VALUES
(1, '新客立减30', 1, 30.00, 100.00, 100, 100, 1, '2026-01-01 00:00:00', '2027-12-31 23:59:59', 1),
(2, '洗护满200减50', 1, 50.00, 200.00, 500, 500, 2, '2026-01-01 00:00:00', '2027-12-31 23:59:59', 1);
