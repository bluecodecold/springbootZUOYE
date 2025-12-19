-- 创建数据库
CREATE DATABASE IF NOT EXISTS property_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE property_management;

-- 创建角色表
CREATE TABLE IF NOT EXISTS role (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建用户表
CREATE TABLE IF NOT EXISTS user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(50),
    phone VARCHAR(20),
    email VARCHAR(100),
    id_card VARCHAR(18),
    status INT DEFAULT 1,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 创建用户角色关系表
CREATE TABLE IF NOT EXISTS user_role (
    user_id INT NOT NULL,
    role_id INT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES role(id) ON DELETE CASCADE
);

-- 创建房屋信息表
CREATE TABLE IF NOT EXISTS house (
    id INT PRIMARY KEY AUTO_INCREMENT,
    house_number VARCHAR(50) NOT NULL UNIQUE,
    building VARCHAR(20),
    unit VARCHAR(20),
    floor INT,
    area DOUBLE,
    house_type VARCHAR(50),
    status INT DEFAULT 1,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建业主房屋关系表
CREATE TABLE IF NOT EXISTS owner_house (
    user_id INT NOT NULL,
    house_id INT NOT NULL,
    PRIMARY KEY (user_id, house_id),
    FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    FOREIGN KEY (house_id) REFERENCES house(id) ON DELETE CASCADE
);

-- 创建账单表
CREATE TABLE IF NOT EXISTS bill (
    id INT PRIMARY KEY AUTO_INCREMENT,
    house_id INT NOT NULL,
    bill_type VARCHAR(50),
    amount DOUBLE NOT NULL,
    due_date DATE,
    status INT DEFAULT 0, -- 0:未缴, 1:已缴, 2:逾期
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (house_id) REFERENCES house(id)
);

-- 创建缴费记录表
CREATE TABLE IF NOT EXISTS payment_record (
    id INT PRIMARY KEY AUTO_INCREMENT,
    bill_id INT NOT NULL,
    user_id INT NOT NULL,
    amount DOUBLE NOT NULL,
    payment_method VARCHAR(50),
    payment_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    transaction_id VARCHAR(100),
    FOREIGN KEY (bill_id) REFERENCES bill(id),
    FOREIGN KEY (user_id) REFERENCES user(id)
);

-- 创建报修工单表
CREATE TABLE IF NOT EXISTS repair_order (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    house_id INT NOT NULL,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    status INT DEFAULT 0, -- 0:待处理, 1:处理中, 2:已完成, 3:已取消
    assign_to INT,
    handle_time TIMESTAMP,
    completion_time TIMESTAMP,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (house_id) REFERENCES house(id),
    FOREIGN KEY (assign_to) REFERENCES user(id)
);

-- 创建公告表
CREATE TABLE IF NOT EXISTS notice (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    author_id INT NOT NULL,
    publish_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expire_time TIMESTAMP,
    status INT DEFAULT 1,
    FOREIGN KEY (author_id) REFERENCES user(id)
);

-- 创建投诉建议表
CREATE TABLE IF NOT EXISTS complaint (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    status INT DEFAULT 0, -- 0:待处理, 1:处理中, 2:已处理
    reply TEXT,
    reply_time TIMESTAMP,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id)
);

-- 创建停车位表
CREATE TABLE IF NOT EXISTS parking_space (
    id INT PRIMARY KEY AUTO_INCREMENT,
    space_number VARCHAR(50) NOT NULL UNIQUE,
    area VARCHAR(50),
    status INT DEFAULT 1, -- 1:可用, 2:已占用, 3:维护中
    monthly_rent DOUBLE NOT NULL,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建停车缴费记录表
CREATE TABLE IF NOT EXISTS parking_payment (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    parking_id INT NOT NULL,
    amount DOUBLE NOT NULL,
    start_time DATE NOT NULL,
    end_time DATE NOT NULL,
    payment_method VARCHAR(50),
    payment_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    transaction_id VARCHAR(100),
    FOREIGN KEY (user_id) REFERENCES user(id),
    FOREIGN KEY (parking_id) REFERENCES parking_space(id)
);

-- 创建通知表
CREATE TABLE IF NOT EXISTS notification (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    is_read INT DEFAULT 0,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id)
);

-- 插入初始角色数据
INSERT INTO role (name, description) VALUES
('owner', '业主'),
('property', '物业管理员'),
('finance', '财务人员'),
('repair', '维修人员');

-- 插入初始用户数据 (密码: 123456, 使用明文)
INSERT INTO user (username, password, real_name, phone, email, status) VALUES
('owner001', '123456', '张三', '13800138000', 'zhangsan@example.com', 1),
('property001', '123456', '李四', '13800138001', 'lisi@example.com', 1),
('finance001', '123456', '王五', '13800138002', 'wangwu@example.com', 1),
('repair001', '123456', '赵六', '13800138003', 'zhaoliu@example.com', 1);

-- 插入用户角色关系
INSERT INTO user_role (user_id, role_id) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4);

-- 插入测试房屋数据
INSERT INTO house (house_number, building, unit, floor, area, house_type) VALUES
('1-1-101', '1号楼', '1单元', 1, 85.5, '两室一厅'),
('1-1-201', '1号楼', '1单元', 2, 85.5, '两室一厅'),
('2-2-302', '2号楼', '2单元', 3, 102.0, '三室一厅');

-- 插入业主房屋关系
INSERT INTO owner_house (user_id, house_id) VALUES
(1, 1);

-- 插入测试账单数据
INSERT INTO bill (house_id, bill_type, amount, due_date, status) VALUES
(1, '物业费', 150.00, '2023-12-31', 0),
(1, '水电费', 85.50, '2023-12-31', 0),
(2, '物业费', 150.00, '2023-12-31', 1);

-- 插入测试公告数据
INSERT INTO notice (title, content, author_id, expire_time) VALUES
('春节放假通知', '春节期间物业值班安排如下...', 2, '2024-02-15 23:59:59'),
('小区停水通知', '因管道维修，明日上午8点至下午5点停水...', 2, '2023-12-31 23:59:59');

-- 插入测试停车位数据
INSERT INTO parking_space (space_number, area, status, monthly_rent) VALUES
('A001', 'A区', 1, 300.00),
('A002', 'A区', 2, 300.00),
('B001', 'B区', 1, 250.00);