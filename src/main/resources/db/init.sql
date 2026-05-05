-- PsyNote 数据库初始化脚本

CREATE DATABASE IF NOT EXISTS psynote DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE psynote;

-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
    `user_id` VARCHAR(50) PRIMARY KEY COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名/学号',
    `password` VARCHAR(100) NOT NULL COMMENT '密码(MD5加密)',
    `email` VARCHAR(100) COMMENT '邮箱',
    `phone` VARCHAR(20) COMMENT '手机号',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_username (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 课程表
CREATE TABLE IF NOT EXISTS `course` (
    `course_id` VARCHAR(50) PRIMARY KEY COMMENT '课程ID',
    `course_name` VARCHAR(100) NOT NULL COMMENT '课程名称',
    `course_code` VARCHAR(50) COMMENT '课程代码',
    `teacher` VARCHAR(50) COMMENT '教师',
    `description` TEXT COMMENT '课程描述',
    `user_id` VARCHAR(50) NOT NULL COMMENT '用户ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_user_id (`user_id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`user_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- 知识库表
CREATE TABLE IF NOT EXISTS `knowledge_base` (
    `kb_id` VARCHAR(50) PRIMARY KEY COMMENT '知识库ID',
    `kb_name` VARCHAR(100) NOT NULL COMMENT '知识库名称',
    `course_id` VARCHAR(50) NOT NULL COMMENT '课程ID',
    `user_id` VARCHAR(50) NOT NULL COMMENT '用户ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_course_id (`course_id`),
    INDEX idx_user_id (`user_id`),
    FOREIGN KEY (`course_id`) REFERENCES `course`(`course_id`) ON DELETE CASCADE,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`user_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='知识库表';

-- 文件表
CREATE TABLE IF NOT EXISTS `file` (
    `file_id` VARCHAR(50) PRIMARY KEY COMMENT '文件ID',
    `file_name` VARCHAR(200) NOT NULL COMMENT '文件名',
    `file_path` VARCHAR(500) NOT NULL COMMENT '文件路径',
    `file_type` VARCHAR(20) COMMENT '文件类型',
    `file_size` BIGINT COMMENT '文件大小(字节)',
    `kb_id` VARCHAR(50) NOT NULL COMMENT '知识库ID',
    `course_id` VARCHAR(50) NOT NULL COMMENT '课程ID',
    `chunk_count` INT DEFAULT 0 COMMENT '分块数量',
    `vector_status` VARCHAR(20) DEFAULT 'pending' COMMENT '向量化状态',
    `upload_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '上传时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_kb_id (`kb_id`),
    INDEX idx_course_id (`course_id`),
    FOREIGN KEY (`kb_id`) REFERENCES `knowledge_base`(`kb_id`) ON DELETE CASCADE,
    FOREIGN KEY (`course_id`) REFERENCES `course`(`course_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文件表';

-- 问答记录表
CREATE TABLE IF NOT EXISTS `qa_record` (
    `qa_id` VARCHAR(50) PRIMARY KEY COMMENT '问答ID',
    `user_id` VARCHAR(50) NOT NULL COMMENT '用户ID',
    `course_id` VARCHAR(50) NOT NULL COMMENT '课程ID',
    `kb_id` VARCHAR(50) NOT NULL COMMENT '知识库ID',
    `question` TEXT NOT NULL COMMENT '问题',
    `answer` TEXT COMMENT '答案',
    `is_found` BOOLEAN DEFAULT TRUE COMMENT '是否找到相关内容',
    `source_list` TEXT COMMENT '来源列表(JSON格式)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_course (`user_id`, `course_id`),
    INDEX idx_kb_id (`kb_id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`user_id`) ON DELETE CASCADE,
    FOREIGN KEY (`course_id`) REFERENCES `course`(`course_id`) ON DELETE CASCADE,
    FOREIGN KEY (`kb_id`) REFERENCES `knowledge_base`(`kb_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答记录表';

-- 试题表
CREATE TABLE IF NOT EXISTS `exam_question` (
    `question_id` VARCHAR(50) PRIMARY KEY COMMENT '题目ID',
    `course_id` VARCHAR(50) NOT NULL COMMENT '课程ID',
    `kb_id` VARCHAR(50) NOT NULL COMMENT '知识库ID',
    `type` VARCHAR(20) NOT NULL COMMENT '题目类型(select/judge/short)',
    `question` TEXT NOT NULL COMMENT '题目内容',
    `options` TEXT COMMENT '选项(JSON格式)',
    `answer` TEXT COMMENT '答案',
    `analysis` TEXT COMMENT '解析',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_course_kb (`course_id`, `kb_id`),
    FOREIGN KEY (`course_id`) REFERENCES `course`(`course_id`) ON DELETE CASCADE,
    FOREIGN KEY (`kb_id`) REFERENCES `knowledge_base`(`kb_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='试题表';

-- 收藏表
CREATE TABLE IF NOT EXISTS `collect` (
    `collect_id` VARCHAR(50) PRIMARY KEY COMMENT '收藏ID',
    `user_id` VARCHAR(50) NOT NULL COMMENT '用户ID',
    `type` VARCHAR(20) NOT NULL COMMENT '收藏类型(qa/exam)',
    `target_id` VARCHAR(50) NOT NULL COMMENT '目标ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_type (`user_id`, `type`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`user_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';
