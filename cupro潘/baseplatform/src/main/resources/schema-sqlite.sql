-- 无人机表
CREATE TABLE IF NOT EXISTS uav (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    serial_number VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    manufacturer VARCHAR(100),
    max_altitude DOUBLE,
    max_speed DOUBLE,
    weight DOUBLE,
    status VARCHAR(20) DEFAULT 'active',
    description TEXT,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建索引
CREATE INDEX IF NOT EXISTS idx_uav_serial_number ON uav(serial_number);
CREATE INDEX IF NOT EXISTS idx_uav_status ON uav(status);
CREATE INDEX IF NOT EXISTS idx_uav_create_time ON uav(create_time);
