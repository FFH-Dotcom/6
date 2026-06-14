package com.md.basePlatform.repository;

// ===== 导入必要的类 =====
import com.md.basePlatform.domain.entity.Uav;  // 无人机实体类
import org.apache.ibatis.annotations.Param;     // MyBatis参数注解

import java.util.List;  // Java集合接口

/**
 * 无人机数据操作层接口（Repository层）
 *
 * 【Repository层的作用】
 * 1. 封装所有数据库操作
 * 2. 提供CRUD（增删改查）方法
 * 3. 作为Service层和Mapper层之间的桥梁
 * 4. 隔离业务逻辑和数据访问逻辑
 *
 * 【为什么要定义接口】
 * 1. 符合依赖倒置原则（高层模块依赖低层接口）
 * 2. 方便替换不同的数据访问实现（如从MyBatis切换到JPA）
 * 3. 便于单元测试（可以Mock接口）
 *
 * 【Repository vs Mapper的区别】
 * - Mapper：MyBatis特有的概念，直接定义SQL
 * - Repository：通用的数据访问层概念，不依赖具体框架
 * - 本项目中Repository调用Mapper，形成两层隔离
 */
public interface UavRepository {

    /**
     * 查询所有无人机
     *
     * 【功能】执行SELECT * FROM uav，返回所有记录
     *
     * @return 无人机列表，可能为空列表（不会返回null）
     */
    List<Uav> findAll();

    /**
     * 根据ID查询无人机
     *
     * 【功能】执行SELECT * FROM uav WHERE id = #{id}
     *
     * @Param("id")
     *   - MyBatis注解，将方法参数id映射到SQL中的#{id}
     *   - 如果只有一个参数，可以省略此注解
     *   - 多参数时必须使用@Param指定名称
     *
     * @param id 无人机的主键ID
     * @return 找到返回Uav实体，未找到返回null
     */
    Uav findById(@Param("id") Long id);

    /**
     * 根据序列号查询无人机
     *
     * 【功能】执行SELECT * FROM uav WHERE serial_number = #{serialNumber}
     * 【用途】可用于检查序列号是否重复
     *
     * @param serialNumber 无人机的序列号（唯一）
     * @return 找到返回Uav实体，未找到返回null
     */
    Uav findBySerialNumber(@Param("serialNumber") String serialNumber);

    /**
     * 插入无人机
     *
     * 【功能】执行INSERT SQL，将新记录保存到数据库
     *
     * @param uav 要插入的无人机实体（不含ID，ID由数据库自动生成）
     * @return 返回影响行数（1表示成功，0表示失败）
     */
    int insert(Uav uav);

    /**
     * 更新无人机
     *
     * 【功能】执行UPDATE SQL，更新已存在的记录
     *
     * @param uav 要更新的无人机实体（必须包含ID）
     * @return 返回影响行数（1表示成功，0表示失败/记录不存在）
     */
    int update(Uav uav);

    /**
     * 删除无人机
     *
     * 【功能】执行DELETE SQL，删除指定ID的记录
     *
     * @param id 要删除的无人机ID
     * @return 返回影响行数（1表示成功，0表示失败/记录不存在）
     */
    int deleteById(@Param("id") Long id);

    /**
     * 统计无人机数量
     *
     * 【功能】执行SELECT COUNT(*) FROM uav
     * 【用途】可用于分页查询、统计报表等
     *
     * @return 数据库中无人机记录的总数
     */
    long count();
}