package com.md.basePlatform.repository.impl;

// ===== 导入必要的类 =====
import com.md.basePlatform.domain.entity.Uav;        // 无人机实体类
import com.md.basePlatform.repository.UavRepository; // Repository接口（本类实现此接口）
import org.mybatis.spring.SqlSessionTemplate;        // MyBatis提供的SQL执行模板类
import org.springframework.stereotype.Repository;    // Spring Repository注解

import javax.annotation.Resource;  // 依赖注入注解
import java.util.List;             // Java集合接口

/**
 * 无人机数据操作层实现类
 *
 * 【Repository实现类的作用】
 * 实现UavRepository接口定义的所有方法
 * 通过SqlSessionTemplate执行MyBatis SQL操作
 *
 * 【注解说明】
 * @Repository
 *   - 标记这是一个Spring管理的Repository组件
 *   - Spring会自动扫描并创建实例放入容器
 *   - 用于数据访问层的Bean标记
 *
 * 【SqlSessionTemplate说明】
 * SqlSessionTemplate是MyBatis-Spring提供的核心类
 * 它封装了SqlSession的操作，提供了：
 * - 自动管理SqlSession的创建和关闭
 * - 自动参与Spring事务
 * - 线程安全，可以在多个Bean中共享
 */
@Repository
public class UavRepositoryImpl implements UavRepository {

    /**
     * 【依赖注入】
     * SqlSessionTemplate是MyBatis-Spring自动配置的Bean
     * 用于执行SQL操作
     *
     * @Resource
     *   - 从Spring容器中注入SqlSessionTemplate
     *   - MyBatis-Spring会自动创建这个Bean
     */
    @Resource
    private SqlSessionTemplate sqlSessionTemplate;

    /**
     * 【Mapper命名空间】
     * 定义Mapper XML文件或注解Mapper接口的完整路径
     * 用于定位SQL语句
     *
     * 格式：包名 + Mapper接口名 + "."
     * 例如：com.md.basePlatform.mapper.UavMapper.
     *
     * 执行SQL时需要拼接方法名：
     * NAMESPACE + "findAll" = "com.md.basePlatform.mapper.UavMapper.findAll"
     */
    private static final String NAMESPACE = "com.md.basePlatform.mapper.UavMapper.";

    /**
     * 查询所有无人机
     *
     * 【实现逻辑】
     * 调用SqlSessionTemplate.selectList执行查询
     *
     * 【selectList方法】
     * - 参数：SQL语句的唯一标识（命名空间+方法名）
     * - 返回：查询结果列表，自动映射为Uav实体
     * - 如果没有结果，返回空列表（不是null）
     *
     * @return 所有无人机列表
     */
    @Override
    public List<Uav> findAll() {
        // 执行查询：NAMESPACE + "findAll" 定位到Mapper中的findAll方法
        // MyBatis会执行对应的SQL：SELECT * FROM uav ORDER BY create_time DESC
        return sqlSessionTemplate.selectList(NAMESPACE + "findAll");
    }

    /**
     * 根据ID查询无人机
     *
     * 【实现逻辑】
     * 调用SqlSessionTemplate.selectOne执行单条查询
     *
     * 【selectOne方法】
     * - 参数1：SQL语句的唯一标识
     * - 参数2：SQL参数（id值）
     * - 返回：单个结果对象，未找到返回null
     *
     * @param id 无人机ID
     * @return Uav实体，不存在时返回null
     */
    @Override
    public Uav findById(Long id) {
        // 执行查询：传入id参数
        // MyBatis会执行：SELECT * FROM uav WHERE id = #{id}
        return sqlSessionTemplate.selectOne(NAMESPACE + "findById", id);
    }

    /**
     * 根据序列号查询无人机
     *
     * @param serialNumber 序列号
     * @return Uav实体，不存在时返回null
     */
    @Override
    public Uav findBySerialNumber(String serialNumber) {
        // 执行查询：传入serialNumber参数
        // MyBatis会执行：SELECT * FROM uav WHERE serial_number = #{serialNumber}
        return sqlSessionTemplate.selectOne(NAMESPACE + "findBySerialNumber", serialNumber);
    }

    /**
     * 插入无人机
     *
     * 【实现逻辑】
     * 调用SqlSessionTemplate.insert执行插入操作
     *
     * 【insert方法】
     * - 参数1：SQL语句的唯一标识
     * - 参数2：要插入的对象（属性会映射到SQL参数）
     * - 返回：影响行数（1表示成功）
     *
     * 【自增ID回填】
     * Mapper中配置了@Options(useGeneratedKeys=true, keyProperty="id")
     * 执行insert后，数据库生成的自增ID会自动回填到uav对象的id属性
     *
     * @param uav 要插入的无人机实体
     * @return 影响行数
     */
    @Override
    public int insert(Uav uav) {
        // 执行插入：传入uav对象
        // MyBatis会将uav的属性映射到SQL参数
        // INSERT INTO uav (...) VALUES (#{serialNumber}, #{name}, ...)
        return sqlSessionTemplate.insert(NAMESPACE + "insert", uav);
    }

    /**
     * 更新无人机
     *
     * 【实现逻辑】
     * 调用SqlSessionTemplate.update执行更新操作
     *
     * 【update方法】
     * - 参数1：SQL语句的唯一标识
     * - 参数2：要更新的对象
     * - 返回：影响行数（1表示成功，0表示记录不存在）
     *
     * @param uav 要更新的无人机实体
     * @return 影响行数
     */
    @Override
    public int update(Uav uav) {
        // 执行更新：传入uav对象
        // MyBatis会执行：UPDATE uav SET ... WHERE id = #{id}
        return sqlSessionTemplate.update(NAMESPACE + "update", uav);
    }

    /**
     * 删除无人机
     *
     * 【实现逻辑】
     * 调用SqlSessionTemplate.delete执行删除操作
     *
     * 【delete方法】
     * - 参数1：SQL语句的唯一标识
     * - 参数2：删除条件参数（id）
     * - 返回：影响行数
     *
     * @param id 要删除的无人机ID
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        // 执行删除：传入id参数
        // MyBatis会执行：DELETE FROM uav WHERE id = #{id}
        return sqlSessionTemplate.delete(NAMESPACE + "deleteById", id);
    }

    /**
     * 统计无人机数量
     *
     * 【实现逻辑】
     * 调用selectOne执行COUNT查询
     *
     * 【返回类型】
     * COUNT(*)返回的是Long类型
     * selectOne会自动将结果转为long类型
     *
     * @return 无人机总数
     */
    @Override
    public long count() {
        // 执行统计查询
        // MyBatis会执行：SELECT COUNT(*) FROM uav
        return sqlSessionTemplate.selectOne(NAMESPACE + "count");
    }
}