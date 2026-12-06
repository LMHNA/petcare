-- =============================================================
-- V2 管理端账号表
-- 与小程序用户表 t_user 分离：C 端用 openid，后台用账号密码
-- Flyway 迁移脚本，由应用启动时自动执行
-- 约定：表名全小写（Linux 服务器 lower_case_table_names=0，大小写敏感）
-- =============================================================

CREATE TABLE t_admin (
    id              BIGINT       NOT NULL COMMENT '主键',
    username        VARCHAR(32)  NOT NULL COMMENT '登录账号',
    password_hash   VARCHAR(100) NOT NULL COMMENT 'BCrypt密码哈希，不存明文',
    nickname        VARCHAR(32)  NOT NULL COMMENT '显示名',
    status          TINYINT      NOT NULL DEFAULT 1 COMMENT '0禁用 1正常',
    last_login_time DATETIME     DEFAULT NULL COMMENT '最后登录时间',
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='管理端账号';

-- 默认账号 admin / 123456
-- 哈希由 BCrypt strength=10 生成，随机盐，每次生成结果都不同属正常
-- Spring 侧必须用 BCryptPasswordEncoder.matches(raw, hash) 校验，不能字符串比较
INSERT INTO t_admin (id, username, password_hash, nickname, status) VALUES
(1, 'admin', '$2b$10$.t940fN6zHxorho1WZ5/MenLo6GjmDmTthMvRag6To4FAW6RcbjJa', '门店管理员', 1);
