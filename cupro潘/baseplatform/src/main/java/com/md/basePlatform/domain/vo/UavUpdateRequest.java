package com.md.basePlatform.domain.vo;

// ===== 导入必要的类 =====
import javax.validation.constraints.NotNull;  // Hibernate Validation注解，校验非null

/**
 * 无人机更新请求VO（View Object）
 *
 * 【与CreateRequest的区别】
 * 1. 必须包含id字段（指定要更新的记录）
 * 2. 其他字段都是可选的（部分更新）
 * 3. 包含status字段（CreateRequest中没有）
 *
 * 【部分更新策略】
 * 前端只需要传递要更新的字段
 * 不传递的字段保持原值不变
 * Service层会判断每个字段是否为null
 *
 * 【前端请求示例】
 * PUT /api/uav
 * Body:
 * {
 *   "id": 1,
 *   "name": "更新后的名称",
 *   "status": "inactive"
 * }
 * 只更新name和status，其他字段保持不变
 */
public class UavUpdateRequest {

    /**
     * 【主键ID】
     * 必填字段，用于定位要更新的记录
     *
     * @NotNull(message = "ID不能为空")
     *   - 校验值不能为null
     *   - 与@NotBlank的区别：@NotNull可以用于任意类型，@NotBlank只能用于字符串
     *   - Long类型使用@NotNull
     */
    @NotNull(message = "ID不能为空")
    private Long id;

    /**
     * 【名称】
     * 可选字段，null时不更新
     */
    private String name;

    /**
     * 【型号】
     * 可选字段，null时不更新
     */
    private String model;

    /**
     * 【制造商】
     * 可选字段，null时不更新
     */
    private String manufacturer;

    /**
     * 【最大飞行高度】
     * 可选字段，null时不更新
     */
    private Double maxAltitude;

    /**
     * 【最大飞行速度】
     * 可选字段，null时不更新
     */
    private Double maxSpeed;

    /**
     * 【重量】
     * 可选字段，null时不更新
     */
    private Double weight;

    /**
     * 【状态】
     * 可选字段，null时不更新
     * CreateRequest中没有此字段（新增时默认为active）
     * 更新时可以修改状态
     */
    private String status;

    /**
     * 【描述】
     * 可选字段，null时不更新
     */
    private String description;

    // ===== Getter和Setter方法 =====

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
     * 获取名称
     * @return 名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置名称
     * @param name 名称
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
     * @return 最大高度
     */
    public Double getMaxAltitude() {
        return maxAltitude;
    }

    /**
     * 设置最大飞行高度
     * @param maxAltitude 最大高度
     */
    public void setMaxAltitude(Double maxAltitude) {
        this.maxAltitude = maxAltitude;
    }

    /**
     * 获取最大飞行速度
     * @return 最大速度
     */
    public Double getMaxSpeed() {
        return maxSpeed;
    }

    /**
     * 设置最大飞行速度
     * @param maxSpeed 最大速度
     */
    public void setMaxSpeed(Double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    /**
     * 获取重量
     * @return 重量
     */
    public Double getWeight() {
        return weight;
    }

    /**
     * 设置重量
     * @param weight 重量
     */
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    /**
     * 获取状态
     * @return 状态
     */
    public String getStatus() {
        return status;
    }

    /**
     * 设置状态
     * @param status 状态
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * 获取描述
     * @return 描述
     */
    public String getDescription() {
        return description;
    }

    /**
     * 设置描述
     * @param description 描述
     */
    public void setDescription(String description) {
        this.description = description;
    }
}