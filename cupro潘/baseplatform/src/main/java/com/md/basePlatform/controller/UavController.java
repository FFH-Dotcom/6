package com.md.basePlatform.controller;

// ===== 导入必要的类 =====
import com.md.basePlatform.domain.entity.Uav;           // 无人机实体类，对应数据库表
import com.md.basePlatform.domain.vo.Result;            // 统一响应结果封装类
import com.md.basePlatform.domain.vo.UavCreateRequest;  // 新增无人机的请求参数类
import com.md.basePlatform.domain.vo.UavUpdateRequest;  // 更新无人机的请求参数类
import com.md.basePlatform.service.UavService;          // 无人机服务接口，处理业务逻辑
import org.springframework.validation.annotation.Validated;  // 启用参数校验
import org.springframework.web.bind.annotation.*;        // Spring Web注解包，包含所有REST相关注解

import javax.annotation.Resource;   // JDK提供的依赖注入注解，用于注入Service
import java.util.List;              // Java集合类，用于返回列表数据

/**
 * 无人机控制器（API入口）
 *
 * 【Controller层的作用】
 * 1. 接收前端发送的HTTP请求
 * 2. 解析请求参数
 * 3. 调用Service层处理业务逻辑
 * 4. 将处理结果封装成统一格式返回给前端
 *
 * 【RESTful API设计原则】
 * - GET：查询操作（幂等，不修改数据）
 * - POST：新增操作
 * - PUT：更新操作
 * - DELETE：删除操作
 *
 * 【注解说明】
 * @RestController = @Controller + @ResponseBody
 *   表示这是一个控制器，且所有方法返回值直接作为HTTP响应体（自动转为JSON）
 *
 * @RequestMapping("/api/uav")
 *   定义该控制器所有方法的URL基础路径，所有API都以 /api/uav 开头
 */
@RestController
@RequestMapping("/api/uav")
public class UavController {

    /**
     * 【依赖注入】
     * @Resource 是JDK提供的注解，用于将UavService的实现类注入到当前类中
     *
     * 【为什么用@Resource而不是@Autowired】
     * - @Resource是Java标准注解（JSR-250）
     * - @Autowired是Spring特有的注解
     * - 两者功能相似，@Resource默认按名称注入，@Autowired默认按类型注入
     *
     * 【注入过程】
     * Spring容器启动时，会扫描所有@Service标注的类，创建实例放入容器
     * 当扫描到这个Controller时，发现@Resource注解，就从容器中找到匹配的Service实例注入
     */
    @Resource
    private UavService uavService;

    /**
     * 【API接口1：查询所有无人机】
     *
     * 【URL】GET http://localhost:8080/api/uav/list
     *
     * 【注解详解】
     * @GetMapping("/list")
     *   - 表示该方法处理HTTP GET请求
     *   - "/list"是相对于类上@RequestMapping的子路径
     *   - 完整URL = 类路径 + 方法路径 = "/api/uav" + "/list" = "/api/uav/list"
     *
     * 【方法执行流程】
     * 1. 前端发送GET请求到 /api/uav/list
     * 2. Spring MVC根据URL映射找到这个方法
     * 3. 执行方法体：调用uavService.findAll()获取所有无人机数据
     * 4. 将结果封装成Result<List<Uav>>对象
     * 5. Spring自动将Result对象序列化为JSON字符串返回给前端
     *
     * 【返回值说明】
     * Result<List<Uav>> 是统一响应格式，包含：
     * - code: 状态码（200表示成功）
     * - message: 提示信息
     * - data: 实际数据（这里是无人机列表）
     *
     * 【前端收到的JSON示例】
     * {
     *   "code": 200,
     *   "message": "操作成功",
     *   "data": [
     *     {"id":1, "serialNumber":"UAV-ABC123", "name":"无人机A", ...},
     *     {"id":2, "serialNumber":"UAV-DEF456", "name":"无人机B", ...}
     *   ]
     * }
     */
    @GetMapping("/list")
    public Result<List<Uav>> list() {
        // 调用Service层查询所有无人机数据
        // Service层会进一步调用Repository层，Repository层调用Mapper执行SQL
        List<Uav> list = uavService.findAll();

        // 将查询结果封装成成功响应返回
        // Result.success(list) 会创建一个code=200, message="操作成功", data=list的Result对象
        return Result.success(list);
    }

    /**
     * 【API接口2：根据ID查询单个无人机】
     *
     * 【URL】GET http://localhost:8080/api/uav/{id}
     * 【示例】GET http://localhost:8080/api/uav/1
     *
     * 【注解详解】
     * @GetMapping("/{id}")
     *   - {id} 是路径变量（Path Variable），表示这个位置的值会作为参数传入方法
     *   - 例如请求 /api/uav/1，则 id=1；请求 /api/uav/5，则 id=5
     *
     * @PathVariable Long id
     *   - 将URL路径中的{id}值绑定到方法参数id上
     *   - Long类型，自动将字符串"1"转为Long类型的数字1
     *   - 如果URL是 /api/uav/abc，转换失败会报错
     *
     * 【方法执行流程】
     * 1. 前端发送GET请求到 /api/uav/1
     * 2. Spring提取路径变量{id}的值"1"，转为Long类型赋给参数id
     * 3. 调用uavService.findById(1)查询ID为1的无人机
     * 4. 判断查询结果是否为null
     * 5. 返回相应结果
     */
    @GetMapping("/{id}")
    public Result<Uav> getById(@PathVariable Long id) {
        // 根据ID调用Service层查询无人机
        Uav uav = uavService.findById(id);

        // 判断是否查到了数据
        // 如果uav为null，说明数据库中没有这个ID的记录
        if (uav == null) {
            // 返回错误响应，code=500，message="无人机不存在"
            return Result.error("无人机不存在");
        }

        // 查到了数据，返回成功响应，data中包含无人机详情
        return Result.success(uav);
    }

    /**
     * 【API接口3：新增无人机】
     *
     * 【URL】POST http://localhost:8080/api/uav
     *
     * 【注解详解】
     * @PostMapping
     *   - 表示该方法处理HTTP POST请求
     *   - 没有指定路径，所以URL就是类路径 /api/uav
     *   - POST请求通常用于新增数据
     *
     * @Validated
     *   - 启用参数校验，会检查request对象中@NotBlank等注解标注的字段
     *   - 如果校验失败，会抛出MethodArgumentNotValidException异常
     *   - GlobalExceptionHandler会捕获并返回错误信息
     *
     * @RequestBody UavCreateRequest request
     *   - 将HTTP请求体（Body）中的JSON字符串反序列化为Java对象
     *   - 前端发送的JSON会被自动转为UavCreateRequest对象
     *
     * 【前端请求示例】
     * POST /api/uav
     * Content-Type: application/json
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
     * 【方法执行流程】
     * 1. 前端发送POST请求，Body中包含JSON数据
     * 2. Spring将JSON反序列化为UavCreateRequest对象
     * 3. @Validated触发参数校验，检查name和model是否为空
     * 4. 校验通过后，调用uavService.create(request)
     * 5. Service层生成序列号、设置时间等，调用Repository保存到数据库
     * 6. 返回成功响应，包含新创建的无人机数据
     */
    @PostMapping
    public Result<Uav> create(@Validated @RequestBody UavCreateRequest request) {
        // 调用Service层创建无人机
        // Service层会：
        // 1. 生成唯一序列号（如UAV-ABC123）
        // 2. 设置状态为active
        // 3. 设置创建时间和更新时间
        // 4. 调用Repository保存到数据库
        Uav uav = uavService.create(request);

        // 返回成功响应，message="新增成功"，data中包含新创建的无人机（含ID）
        return Result.success("新增成功", uav);
    }

    /**
     * 【API接口4：更新无人机】
     *
     * 【URL】PUT http://localhost:8080/api/uav
     *
     * 【注解详解】
     * @PutMapping
     *   - 表示该方法处理HTTP PUT请求
     *   - PUT请求通常用于更新数据
     *   - URL同POST，都是 /api/uav，但HTTP方法不同
     *
     * @Validated @RequestBody UavUpdateRequest request
     *   - 同POST，将JSON转为Java对象并校验
     *   - UavUpdateRequest必须有id字段，用于指定要更新哪条记录
     *
     * 【前端请求示例】
     * PUT /api/uav
     * Content-Type: application/json
     * Body:
     * {
     *   "id": 1,
     *   "name": "更新后的名称",
     *   "status": "inactive",
     *   "description": "已停用"
     * }
     *
     * 【方法执行流程】
     * 1. 前端发送PUT请求，Body中包含要更新的数据（必须包含id）
     * 2. Spring将JSON转为UavUpdateRequest对象
     * 3. 校验id字段不为空
     * 4. 调用uavService.update(request)
     * 5. Service层先查询原数据，再更新指定字段，保存到数据库
     * 6. 返回成功响应
     */
    @PutMapping
    public Result<Uav> update(@Validated @RequestBody UavUpdateRequest request) {
        // 调用Service层更新无人机
        // Service层会：
        // 1. 根据id查询原数据
        // 2. 如果不存在，抛出异常
        // 3. 更新request中提供的字段（只更新非null字段）
        // 4. 设置更新时间
        // 5. 保存到数据库
        Uav uav = uavService.update(request);

        // 返回成功响应，包含更新后的无人机数据
        return Result.success("更新成功", uav);
    }

    /**
     * 【API接口5：删除无人机】
     *
     * 【URL】DELETE http://localhost:8080/api/uav/{id}
     * 【示例】DELETE http://localhost:8080/api/uav/1
     *
     * 【注解详解】
     * @DeleteMapping("/{id}")
     *   - 表示该方法处理HTTP DELETE请求
     *   - {id}是路径变量，指定要删除的记录ID
     *
     * @PathVariable Long id
     *   - 同GET方法，从URL路径中获取id值
     *
     * 【方法执行流程】
     * 1. 前端发送DELETE请求到 /api/uav/1
     * 2. Spring提取路径变量id=1
     * 3. 调用uavService.delete(1)
     * 4. Service层先查询是否存在，存在则删除
     * 5. 返回成功响应（无数据）
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        // 调用Service层删除无人机
        // Service层会：
        // 1. 根据id查询是否存在
        // 2. 如果不存在，抛出异常
        // 3. 调用Repository删除数据库记录
        uavService.delete(id);

        // 返回成功响应，Result<Void>表示data为空
        // 只有code和message，没有具体数据
        return Result.success("删除成功");
    }
}