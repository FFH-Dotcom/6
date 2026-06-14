package com.md.basePlatform.service.impl;

// ===== 导入必要的类 =====
import com.md.basePlatform.domain.entity.Uav;           // 无人机实体类
import com.md.basePlatform.domain.vo.UavCreateRequest;  // 新增请求参数类
import com.md.basePlatform.domain.vo.UavUpdateRequest;  // 更新请求参数类
import com.md.basePlatform.repository.UavRepository;    // 数据访问层接口
import com.md.basePlatform.service.UavService;          // 服务层接口（本类实现此接口）
import org.springframework.stereotype.Service;          // Spring服务注解
import org.springframework.transaction.annotation.Transactional; // 事务注解

import javax.annotation.Resource;   // 依赖注入注解
import java.time.LocalDateTime;     // Java8时间类，用于处理日期时间
import java.util.List;              // Java集合接口
import java.util.UUID;              // Java UUID类，用于生成唯一标识

/**
 * 无人机服务层实现类
 *
 * 【Service实现类的作用】
 * 实现UavService接口定义的所有方法
 * 包含具体的业务逻辑处理
 *
 * 【注解说明】
 * @Service
 *   - 标记这是一个Spring管理的Service组件
 *   - Spring会自动扫描并创建实例放入容器
 *   - 默认bean名称为类名首字母小写：uavServiceImpl
 *
 * 【调用链路】
 * Controller → Service → Repository → Mapper → Database
 */
@Service
public class UavServiceImpl implements UavService {

    /**
     * 【依赖注入】
     * 注入UavRepository，用于执行数据库操作
     *
     * @Resource
     *   - 从Spring容器中找到UavRepository的实现类注入
     *   - Service层通过Repository层访问数据库
     *   - 遵循分层架构原则：Service不直接操作数据库
     */
    @Resource
    private UavRepository uavRepository;

    /**
     * 查询所有无人机
     *
     * 【实现逻辑】
     * 直接调用Repository的findAll方法
     * Service层在此方法中没有额外业务逻辑
     *
     * 【调用链】
     * Controller.list() → Service.findAll() → Repository.findAll() → Mapper.findAll() → SQL
     *
     * @return 所有无人机列表
     */
    @Override
    public List<Uav> findAll() {
        // 调用Repository层查询所有数据
        return uavRepository.findAll();
    }

    /**
     * 根据ID查询无人机
     *
     * 【实现逻辑】
     * 直接调用Repository的findById方法
     *
     * @param id 无人机ID
     * @return Uav实体，不存在时返回null
     */
    @Override
    public Uav findById(Long id) {
        // 调用Repository层根据ID查询
        return uavRepository.findById(id);
    }

    /**
     * 新增无人机
     *
     * 【注解说明】
     * @Transactional
     *   - 开启事务管理
     *   - 方法执行成功则提交事务
     *   - 方法抛出异常则回滚事务
     *   - 保证数据一致性：要么全部成功，要么全部失败
     *
     * 【业务逻辑】
     * 1. 创建新的Uav实体对象
     * 2. 生成唯一序列号（业务逻辑）
     * 3. 从request中获取用户输入的数据
     * 4. 设置默认状态和系统时间
     * 5. 调用Repository保存到数据库
     *
     * @param request 新增请求参数
     * @return 创建成功的Uav实体（含生成的ID）
     */
    @Override
    @Transactional  // 开启事务，保证insert操作的原子性
    public Uav create(UavCreateRequest request) {
        // ===== 第1步：创建实体对象 =====
        Uav uav = new Uav();

        // ===== 第2步：生成唯一序列号 =====
        // 序列号由系统自动生成，格式如：UAV-ABC123
        // 这是业务逻辑，不是用户输入的
        uav.setSerialNumber(generateSerialNumber());

        // ===== 第3步：从request中获取用户输入 =====
        // request是前端传来的参数，包含用户填写的数据
        uav.setName(request.getName());           // 无人机名称
        uav.setModel(request.getModel());         // 型号
        uav.setManufacturer(request.getManufacturer()); // 制造商
        uav.setMaxAltitude(request.getMaxAltitude());   // 最大飞行高度
        uav.setMaxSpeed(request.getMaxSpeed());         // 最大飞行速度
        uav.setWeight(request.getWeight());             // 重量
        uav.setDescription(request.getDescription());   // 描述

        // ===== 第4步：设置系统默认值 =====
        // 状态默认为"active"，表示可用
        uav.setStatus("active");

        // ===== 第5步：设置时间戳 =====
        // LocalDateTime.now()获取当前系统时间
        // 创建时间和更新时间都设置为当前时间
        uav.setCreateTime(LocalDateTime.now());
        uav.setUpdateTime(LocalDateTime.now());

        // ===== 第6步：保存到数据库 =====
        // 调用Repository的insert方法执行INSERT SQL
        // insert成功后，MyBatis会将自增ID回填到uav对象中
        uavRepository.insert(uav);

        // ===== 第7步：返回创建成功的实体 =====
        // 此时uav对象已包含数据库生成的ID
        return uav;
    }

    /**
     * 更新无人机
     *
     * 【业务逻辑】
     * 1. 根据ID查询原数据
     * 2. 校验数据是否存在
     * 3. 只更新request中提供的非null字段（部分更新策略）
     * 4. 设置更新时间
     * 5. 保存到数据库
     *
     * 【部分更新策略】
     * 如果request中某个字段为null，则不更新该字段
     * 这样前端只需要传递要更新的字段，不必传递所有字段
     *
     * @param request 更新请求参数（必须包含id）
     * @return 更新后的Uav实体
     */
    @Override
    @Transactional  // 开启事务，保证更新操作的原子性
    public Uav update(UavUpdateRequest request) {
        // ===== 第1步：查询原数据 =====
        // 根据request中的id查询数据库中的原始记录
        Uav uav = uavRepository.findById(request.getId());

        // ===== 第2步：校验数据是否存在 =====
        // 如果查询结果为null，说明该ID的记录不存在
        if (uav == null) {
            // 抛出运行时异常，事务会自动回滚
            // GlobalExceptionHandler会捕获并返回错误响应
            throw new RuntimeException("无人机不存在");
        }

        // ===== 第3步：部分更新（只更新非null字段）=====
        // 判断request中每个字段是否为null
        // 如果不为null，则更新到uav实体中

        // 更新名称（如果提供了新名称）
        if (request.getName() != null) {
            uav.setName(request.getName());
        }

        // 更新型号（如果提供了新型号）
        if (request.getModel() != null) {
            uav.setModel(request.getModel());
        }

        // 更新制造商（如果提供了新制造商）
        if (request.getManufacturer() != null) {
            uav.setManufacturer(request.getManufacturer());
        }

        // 更新最大飞行高度（如果提供了新值）
        if (request.getMaxAltitude() != null) {
            uav.setMaxAltitude(request.getMaxAltitude());
        }

        // 更新最大飞行速度（如果提供了新值）
        if (request.getMaxSpeed() != null) {
            uav.setMaxSpeed(request.getMaxSpeed());
        }

        // 更新重量（如果提供了新值）
        if (request.getWeight() != null) {
            uav.setWeight(request.getWeight());
        }

        // 更新状态（如果提供了新状态）
        if (request.getStatus() != null) {
            uav.setStatus(request.getStatus());
        }

        // 更新描述（如果提供了新描述）
        if (request.getDescription() != null) {
            uav.setDescription(request.getDescription());
        }

        // ===== 第4步：设置更新时间 =====
        // 无论更新了哪些字段，都要更新updateTime
        uav.setUpdateTime(LocalDateTime.now());

        // ===== 第5步：保存到数据库 =====
        // 调用Repository的update方法执行UPDATE SQL
        uavRepository.update(uav);

        // ===== 第6步：返回更新后的实体 =====
        return uav;
    }

    /**
     * 删除无人机
     *
     * 【业务逻辑】
     * 1. 根据ID查询是否存在
     * 2. 校验数据是否存在
     * 3. 执行删除操作
     *
     * @param id 要删除的无人机ID
     */
    @Override
    @Transactional  // 开启事务，保证删除操作的原子性
    public void delete(Long id) {
        // ===== 第1步：查询数据是否存在 =====
        Uav uav = uavRepository.findById(id);

        // ===== 第2步：校验数据是否存在 =====
        if (uav == null) {
            // 如果不存在，抛出异常
            throw new RuntimeException("无人机不存在");
        }

        // ===== 第3步：执行删除 =====
        // 调用Repository的deleteById方法执行DELETE SQL
        uavRepository.deleteById(id);
    }

    /**
     * 生成唯一序列号
     *
     * 【私有方法】只在本类内部使用
     *
     * 【生成规则】
     * 格式：UAV-XXXXXXXX
     * - UAV：固定前缀，表示无人机
     * - XXXXXXXX：8位随机字符（来自UUID）
     *
     * 【UUID说明】
     * UUID.randomUUID()生成36位的唯一标识符
     * 格式如：550e8400-e29b-41d4-a716-446655440000
     * substring(0,8)取前8位：550e8400
     * toUpperCase()转为大写：550E8400
     *
     * 【为什么用UUID】
     * UUID是全球唯一的，不会重复
     * 适合作为序列号的基础
     *
     * @return 生成的序列号，如：UAV-550E8400
     */
    private String generateSerialNumber() {
        // 生成UUID，取前8位，转大写，加上前缀
        return "UAV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}