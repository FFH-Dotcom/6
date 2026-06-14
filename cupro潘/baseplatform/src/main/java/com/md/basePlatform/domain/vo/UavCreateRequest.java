package com.md.basePlatform.domain.vo;

// ===== 导入必要的类 =====
import javax.validation.constraints.NotBlank;  // Hibernate Validation注解，校验非空字符串

/**
 * 无人机新增请求VO（View Object）
 *
 * 【VO的作用】
 * 1. 射前端发送的请求参数
 * 2. 用于接收POST请求的Body数据
 * 3. 包含参数校验规则
 *
 * 【为什么不用Entity接收参数】
 * 1. Entity包含所有字段（包括系统生成的字段如ID、序列号）
 * 2. 用户只能输入部分字段
 * 3. 使用VO可以明确区分用户输入和系统生成的字段
 * 4. 可以在VO上添加校验注解
 *
 * 【前端请求示例】
 * POST /api/uav
 * Body:
 * {
 *   "name": "测试无人机",
 *   "model": "DJI-M300",
 *   "manufacturer": "大疆",
 *   "maxAltitude": 500.0,
 *   "maxSpeed": 80.0,
 *   "weight": 6.5,
 *   "description": "工业级无人机"
 * }
 *
 * 【参数校验】
 * 使用Hibernate Validation注解进行校验
 * Controller中使用@Validated触发校验
 */
public class UavCreateRequest {

    /**
     * 【无人机名称】
     * 必填字段
     *
     * @NotBlank(message = "名称不能为空")
     *   - 校验字符串不能为空（不能为null、空字符串、纯空格）
     *   - message指定校验失败时的提示信息
     *   - Controller使用@Validated时自动触发校验
     *   - 校验失败会抛出MethodArgumentNotValidException
     */
    @NotBlank(message = "名称不能为空")
    private String name;

    /**
     * 【型号】
     * 必填字段
     *
     * @NotBlank
     *   - 同上，校验非空字符串
     */
    @NotBlank(message = "型号不能为空")
    private String model;

    /**
     * 【制造商】
     * 可选字段，无校验
     */
    private String manufacturer;

    /**
     * 【最大飞行高度】
     * 可选字段，Double类型
     */
    private Double maxAltitude;

    /**
     * 【最大飞行速度】
     * 可选字段，Double类型
     */
    private Double maxSpeed;

    /**
     * 【重量】
     * 可选字段，Double类型
     */
    private Double weight;

    /**
     * 【描述】
     * 可选字段，文本类型
     */
    private String description;

    // ===== Getter和Setter方法 =====
    // 用于Spring将JSON反序列化为对象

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
     * @return 型号
     */
    public String getModel() {
        return model;
    }

    /**
     * 设置型号
     * @param model 型号
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * 获取制造商
     * @return 制造商
     */
    public String getManufacturer() {
        return manufacturer;
    }

    /**
     * 设置制造商
     * @param manufacturer 制造商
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
}