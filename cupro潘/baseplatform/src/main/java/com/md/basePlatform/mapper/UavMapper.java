package com.md.basePlatform.mapper;

// ===== 导入必要的类 =====
import com.md.basePlatform.domain.entity.Uav;  // 无人机实体类
import org.apache.ibatis.annotations.*;         // MyBatis注解包，包含所有SQL注解

import java.util.List;  // Java集合接口

/**
 * 无人机Mapper接口（MyBatis SQL映射）
 *
 * 【Mapper层的作用】
 * 1. 定义SQL语句与Java方法的映射关系
 * 2. 使用注解或XML配置SQL
 * 3. MyBatis会自动实现此接口，生成代理对象
 * 4. 调用方法时自动执行对应的SQL
 *
 * 【注解式SQL】
 * 本项目使用注解方式定义SQL（也可以用XML文件）
 * 优点：代码简洁，SQL与方法在同一文件
 * 缺点：复杂SQL不适合用注解
 *
 * 【MyBatis代理机制】
 * MyBatis扫描此接口后，会使用动态代理创建实现类
 * 调用方法时，代理对象会：
 * 1. 找到对应的SQL语句
 * 2. 设置参数
 * 3. 执行SQL
 * 4. 将结果映射为Java对象
 */
public interface UavMapper {

    /**
     * 查询所有无人机
     *
     * 【注解说明】
     * @Select("SQL语句")
     *   - 定义SELECT查询语句
     *   - MyBatis会自动执行此SQL
     *   - 结果自动映射为List<Uav>
     *
     * 【SQL解析】
     * SELECT * FROM uav
     *   - 查询uav表的所有列
     * ORDER BY create_time DESC
     *   - 按创建时间降序排列（最新的在前）
     *
     * 【结果映射】
     * MyBatis会自动将数据库列映射到Uav属性：
     * - id → id
     * - serial_number → serialNumber（驼峰转换）
     * - name → name
     * - create_time → createTime
     * ...
     *
     * @return 无人机列表
     */
    @Select("SELECT * FROM uav ORDER BY create_time DESC")
    List<Uav> findAll();

    /**
     * 根据ID查询无人机
     *
     * 【注解说明】
     * @Select
     *   - 同上，定义SELECT查询
     *
     * #{id}
     *   - MyBatis参数占位符
     *   - 会将方法参数id的值替换到这里
     *   - 使用PreparedStatement，防止SQL注入
     *
     * 【SQL解析】
     * SELECT * FROM uav WHERE id = #{id}
     *   - 根据主键id查询单条记录
     *
     * @param id 无人机ID
     * @return 单个Uav实体
     */
    @Select("SELECT * FROM uav WHERE id = #{id}")
    Uav findById(@Param("id") Long id);

    /**
     * 根据序列号查询无人机
     *
     * 【用途】
     * 检查序列号是否已存在（序列号唯一）
     *
     * @param serialNumber 序列号
     * @return Uav实体
     */
    @Select("SELECT * FROM uav WHERE serial_number = #{serialNumber}")
    Uav findBySerialNumber(@Param("serialNumber") String serialNumber);

    /**
     * 插入无人机
     *
     * 【注解说明】
     * @Insert("SQL语句")
     *   - 定义INSERT插入语句
     *
     * @Options(useGeneratedKeys = true, keyProperty = "id")
     *   - useGeneratedKeys=true：使用数据库自增主键
     *   - keyProperty="id"：将生成的主键值回填到uav对象的id属性
     *   - 执行insert后，uav.getId()就能获取到数据库生成的ID
     *
     * 【SQL解析】
     * INSERT INTO uav (列名列表)
     * VALUES (#{属性名}, ...)
     *   - #{serialNumber}会被替换为uav.getSerialNumber()的值
     *   - #{name}会被替换为uav.getName()的值
     *   - 所有属性都会自动映射
     *
     * 【参数映射】
     * MyBatis会将Uav对象的属性映射到SQL参数：
     * #{serialNumber} → uav.serialNumber
     * #{name} → uav.name
     * #{createTime} → uav.createTime
     * ...
     *
     * @param uav 要插入的无人机实体
     * @return 影响行数
     */
    @Insert("INSERT INTO uav (serial_number, name, model, manufacturer, max_altitude, max_speed, weight, status, description, create_time, update_time) " +
            "VALUES (#{serialNumber}, #{name}, #{model}, #{manufacturer}, #{maxAltitude}, #{maxSpeed}, #{weight}, #{status}, #{description}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Uav uav);

    /**
     * 更新无人机
     *
     * 【注解说明】
     * @Update("SQL语句")
     *   - 定义UPDATE更新语句
     *
     * 【SQL解析】
     * UPDATE uav
     *   - 更新uav表
     * SET name = #{name}, model = #{model}, ...
     *   - 设置要更新的列，#{属性名}映射到参数
     * WHERE id = #{id}
     *   - 根据id定位要更新的记录
     *
     * 【注意】
     * 这里更新了所有字段，不是部分更新
     * 部分更新的逻辑在Service层实现（判断null）
     *
     * @param uav 要更新的无人机实体
     * @return 影响行数
     */
    @Update("UPDATE uav SET name = #{name}, model = #{model}, manufacturer = #{manufacturer}, " +
            "max_altitude = #{maxAltitude}, max_speed = #{maxSpeed}, weight = #{weight}, " +
            "status = #{status}, description = #{description}, update_time = #{updateTime} " +
            "WHERE id = #{id}")
    int update(Uav uav);

    /**
     * 删除无人机
     *
     * 【注解说明】
     * @Delete("SQL语句")
     *   - 定义DELETE删除语句
     *
     * 【SQL解析】
     * DELETE FROM uav WHERE id = #{id}
     *   - 根据id删除记录
     *
     * @param id 要删除的无人机ID
     * @return 影响行数
     */
    @Delete("DELETE FROM uav WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    /**
     * 统计无人机数量
     *
     * 【SQL解析】
     * SELECT COUNT(*) FROM uav
     *   - 统计uav表的记录总数
     *
     * 【返回类型】
     * COUNT(*)返回的是数值
     * MyBatis会自动转为long类型
     *
     * @return 无人机总数
     */
    @Select("SELECT COUNT(*) FROM uav")
    long count();
}