package com.md.basePlatform.domain.entity;

// ===== 导入必要的类 =====
import java.io.Serializable;    // Java序列化接口，使对象可以被序列化
import java.time.LocalDateTime; // Java8时间类，表示日期时间

/**
 * 无人机实体类（Entity）
 *
 * 【Entity的作用】
 * 1. 对应数据库表的一行记录
 * 2. 包含数据库表的所有字段
 * 3. 用于在各层之间传递数据
 * 4. MyBatis会将SQL结果映射为此类对象
 *
 * 【对应数据库表】
 * CREATE TABLE uav (
 *   id INTEGER PRIMARY KEY,          -- 主键ID
 *   serial_number VARCHAR(50),       -- 序列号
 *   name VARCHAR(100),               -- 名称
 *   model VARCHAR(100),              -- 型号
 *   manufacturer VARCHAR(100),       -- 制造商
 *   max_altitude DOUBLE,             -- 最大飞行高度
 *   max_speed DOUBLE,                -- 最大飞行速度
 *   weight DOUBLE,                   -- 重量
 *   status VARCHAR(20),              -- 状态
 *   description TEXT,                -- 描述
 *   create_time TIMESTAMP,           -- 创建时间
 *   update_time TIMESTAMP            -- 更新时间
 * )
 *
 * 【字段映射】
 * MyBatis配置了map-underscore-to-camel-case=true
 * 所以数据库字段会自动映射到Java属性：
 * - serial_number → serialNumber
 * - max_altitude → maxAltitude
 * - create_time → createTime
 *
 * 【Serializable接口】
 * 实现此接口使对象可以被序列化
 * 序列化：将对象转为字节流，用于：
 * - 网络传输
 * - 缓存存储
 * - 会话保存
 */
public class Uav implements Serializable {

    /**
     * 【序列化版本号】
     * 用于验证序列化对象的版本一致性
     * 如果反序列化时版本号不匹配，会抛出InvalidClassException
     * 1L表示版本1
     */
    private static final long serialVersionUID = 1L;

    // ===== 实体属性定义 =====
    // 每个属性对应数据库表的一个字段

    /**
     * 【主键ID】
     * Long类型，对应数据库INTEGER PRIMARY KEY
     * 由数据库自动生成（自增）
     * insert后MyBatis会自动回填此值
     */
    private Long id;

    /**
     * 【序列号】
     * 无人机的唯一标识符
     * 由系统自动生成，格式如：UAV-ABC123
     * 对应数据库serial_number字段
     */
    private String serialNumber;

    /**
     * 【名称】
     * 无人机的显示名称
     * 用户输入，必填字段
     */
    private String name;

    /**
     * 【型号】
     * 无人机的型号，如DJI-M300
     * 用户输入，必填字段
     */
    private String model;

    /**
     * 【制造商】
     * 无人机的制造商，如"大疆"
     * 用户输入，可选字段
     */
    private String manufacturer;

    /**
     * 【最大飞行高度】
     * 单位：米
     * Double类型，支持小数
     */
    private Double maxAltitude;

    /**
     * 【最大飞行速度】
     * 单位：公里/小时
     * Double类型，支持小数
     */
    private Double maxSpeed;

    /**
     * 【重量】
     * 单位：千克
     * Double类型，支持小数
     */
    private Double weight;

    /**
     * 【状态】
     * 无人机的当前状态
     * active：可用
     * inactive：停用
     * maintenance：维护中
     * 系统默认设置为"active"
     */
    private String status;

    /**
     * 【描述】
     * 无人机的详细描述
     * TEXT类型，可以存储较长文本
     */
    private String description;

    /**
     * 【创建时间】
     * 记录创建的时间戳
     * LocalDateTime类型，精确到秒
     * insert时由Service层设置
     */
    private LocalDateTime createTime;

    /**
     * 【更新时间】
     * 记录最后更新的时间戳
     * insert和update时都会更新
     */
    private LocalDateTime updateTime;

    // ===== 构造方法 =====

    /**
     * 【无参构造方法】
     * 必须提供，MyBatis创建对象时需要
     * MyBatis先调用无参构造创建对象，再通过setter设置属性
     */
    public Uav() {
    }

    // ===== Getter和Setter方法 =====
    // JavaBean规范要求提供getter和setter
    // 用于读取和设置属性值

    /**
     * 获取ID
     * @return 主键ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置ID
     * @param id 主键ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取序列号
     * @return 序列号字符串
     */
    public String getSerialNumber() {
        return serialNumber;
    }

    /**
     * 设置序列号
     * @param serialNumber 序列号字符串
     */
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    /**
     * 获取名称
     * @return 无人机名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置名称
     * @param name 无人机名称
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取型号
     * @return 型号字符串
     */
    public String getModel() {
        return model;
    }

    /**
     * 设置型号
     * @param model 型号字符串
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * 获取制造商
     * @return 制造商字符串
     */
    public String getManufacturer() {
        return manufacturer;
    }

    /**
     * 设置制造商
     * @param manufacturer 制造商字符串
     */
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    /**
     * 获取最大飞行高度
     * @return 最大高度（米）
     */
    public Double getMaxAltitude() {
        return maxAltitude;
    }

    /**
     * 设置最大飞行高度
     * @param maxAltitude 最大高度（米）
     */
    public void setMaxAltitude(Double maxAltitude) {
        this.maxAltitude = maxAltitude;
    }

    /**
     * 获取最大飞行速度
     * @return 最大速度（公里/小时）
     */
    public Double getMaxSpeed() {
        return maxSpeed;
    }

    /**
     * 设置最大飞行速度
     * @param maxSpeed 最大速度（公里/小时）
     */
    public void setMaxSpeed(Double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    /**
     * 获取重量
     * @return 重量（千克）
     */
    public Double getWeight() {
        return weight;
    }

    /**
     * 设置重量
     * @param weight 重量（千克）
     */
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    /**
     * 获取状态
     * @return 状态字符串
     */
    public String getStatus() {
        return status;
    }

    /**
     * 设置状态
     * @param status 状态字符串
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * 获取描述
     * @return 描述文本
     */
    public String getDescription() {
        return description;
    }

    /**
     * 设置描述
     * @param description 描述文本
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * 获取创建时间
     * @return 创建时间
     */
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置创建时间
     * @param createTime 创建时间
     */
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取更新时间
     * @return 更新时间
     */
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    /**
     * 设置更新时间
     * @param updateTime 更新时间
     */
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}