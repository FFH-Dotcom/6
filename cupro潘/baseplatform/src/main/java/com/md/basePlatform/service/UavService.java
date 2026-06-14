package com.md.basePlatform.service;

// ===== 导入必要的类 =====
import com.md.basePlatform.domain.entity.Uav;           // 无人机实体类
import com.md.basePlatform.domain.vo.UavCreateRequest;  // 新增请求参数类
import com.md.basePlatform.domain.vo.UavUpdateRequest;  // 更新请求参数类

import java.util.List;  // Java集合接口

/**
 * 无人机服务层接口
 *
 * 【Service层的作用】
 * 1. 处理业务逻辑（如生成序列号、设置时间等）
 * 2. 协调多个Repository完成复杂操作
 * 3. 提供事务管理（保证数据一致性）
 * 4. 作为Controller和Repository之间的桥梁
 *
 * 【为什么要定义接口】
 * 1. 符合面向接口编程原则
 * 2. 方便扩展和替换实现
 * 3. 支持AOP代理（Spring事务管理需要接口）
 * 4. 便于单元测试（可以Mock接口）
 *
 * 【设计模式】
 * 这是典型的"接口-实现分离"设计模式
 * 接口定义"做什么"，实现类定义"怎么做"
 */
public interface UavService {

    /**
     * 查询所有无人机
     *
     * 【功能】获取数据库中所有无人机记录
     * 【返回】无人机实体列表
     *
     * @return List<Uav> 无人机列表，可能为空列表
     */
    List<Uav> findAll();

    /**
     * 根据ID查询无人机
     *
     * 【功能】根据主键ID查询单个无人机
     * 【参数】id - 无人机的主键ID
     * 【返回】找到则返回Uav实体，未找到返回null
     *
     * @param id 无人机ID（主键）
     * @return Uav实体对象，不存在时返回null
     */
    Uav findById(Long id);

    /**
     * 新增无人机
     *
     * 【功能】创建新的无人机记录
     * 【业务逻辑】
     * 1. 生成唯一序列号
     * 2. 设置默认状态为active
     * 3. 设置创建时间和更新时间
     * 4. 保存到数据库
     *
     * @param request 新增请求参数（包含用户输入的数据）
     * @return 创建成功的Uav实体（包含生成的ID和序列号）
     */
    Uav create(UavCreateRequest request);

    /**
     * 更新无人机
     *
     * 【功能】更新已存在的无人机记录
     * 【业务逻辑】
     * 1. 根据ID查询原数据
     * 2. 校验是否存在
     * 3. 只更新非null字段（部分更新）
     * 4. 设置更新时间
     * 5. 保存到数据库
     *
     * @param request 更新请求参数（必须包含id，其他字段可选）
     * @return 更新后的Uav实体
     */
    Uav update(UavUpdateRequest request);

    /**
     * 删除无人机
     *
     * 【功能】根据ID删除无人机记录
     * 【业务逻辑】
     * 1. 根据ID查询是否存在
     * 2. 校验是否存在
     * 3. 执行删除操作
     *
     * @param id 要删除的无人机ID
     */
    void delete(Long id);
}