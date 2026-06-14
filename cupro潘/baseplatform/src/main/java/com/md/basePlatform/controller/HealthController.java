package com.md.basePlatform.controller;

// ===== 导入必要的类 =====
import org.springframework.web.bind.annotation.GetMapping;  // 处理GET请求的注解
import org.springframework.web.bind.annotation.RestController; // REST控制器注解

import java.util.HashMap;  // HashMap集合，用于构建JSON响应
import java.util.Map;      // Map接口

/**
 * 健康检查控制器
 *
 * 【作用】
 * 提供一个简单的API接口，用于检查服务是否正常运行
 * 通常用于：
 * 1. 监控系统检测服务状态
 * 2. 负载均衡器判断服务是否健康
 * 3. 前端判断后端服务是否可用
 *
 * 【URL】GET http://localhost:8080/api/health
 *
 * 【返回示例】
 * {
 *   "status": "UP",           // 表示服务正常运行
 *   "timestamp": 1234567890   // 当前时间戳（毫秒）
 * }
 */
@RestController  // 标记为REST控制器，返回值自动转为JSON
public class HealthController {

    /**
     * 健康检查接口
     *
     * @GetMapping("/api/health")
     *   - 处理GET请求
     *   - URL路径：/api/health
     *   - 注意：这个路径没有被拦截器拦截（在WebConfig中排除了）
     *
     * 【方法执行流程】
     * 1. 监控系统发送GET请求到 /api/health
     * 2. Spring找到这个方法并执行
     * 3. 创建Map对象，放入status和timestamp
     * 4. Spring将Map转为JSON返回
     *
     * 【返回值】
     * Map<String, Object> 直接作为响应体返回
     * Spring会自动将其序列化为JSON
     */
    @GetMapping("/api/health")
    public Map<String, Object> health() {
        // 创建HashMap用于存放响应数据
        Map<String, Object> result = new HashMap<>();

        // 设置status字段为"UP"，表示服务正常
        // 如果服务异常，可以返回"DOWN"
        result.put("status", "UP");

        // 设置timestamp字段为当前时间戳
        // System.currentTimeMillis()返回当前时间的毫秒值
        // 用于让监控方知道响应的时间
        result.put("timestamp", System.currentTimeMillis());

        // 返回Map，Spring会自动转为JSON
        // 例如：{"status":"UP","timestamp":1701234567890}
        return result;
    }
}