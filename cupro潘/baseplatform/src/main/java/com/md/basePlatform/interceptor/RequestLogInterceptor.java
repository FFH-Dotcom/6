package com.md.basePlatform.interceptor;

// ===== 导入必要的类 =====
import org.slf4j.Logger;                // SLF4J日志接口
import org.slf4j.LoggerFactory;         // SLF4J日志工厂，用于创建Logger
import org.springframework.stereotype.Component;  // Spring组件注解
import org.springframework.web.servlet.HandlerInterceptor;  // Spring MVC拦截器接口
import org.springframework.web.servlet.ModelAndView;        // Spring MVC视图模型

import javax.servlet.http.HttpServletRequest;   // HTTP请求对象
import javax.servlet.http.HttpServletResponse;  // HTTP响应对象

/**
 * 请求日志拦截器 - 打印请求信息
 *
 * 【Interceptor层的作用】
 * 1. 在请求到达Controller之前进行预处理
 * 2. 在请求处理完成后进行后处理
 * 3. 可以用于：日志记录、权限验证、参数校验等
 *
 * 【拦截器与过滤器的区别】
 * - 拦截器（Interceptor）：Spring MVC提供，在DispatcherServlet之后
 * - 过滤器（Filter）：Servlet规范提供，在DispatcherServlet之前
 * - 拦截器可以访问Controller信息，过滤器不能
 *
 * 【注解说明】
 * @Component
 *   - 标记这是一个Spring管理的组件
 *   - Spring会扫描并创建实例放入容器
 *   - 在WebConfig中通过@Resource注入
 *
 * 【HandlerInterceptor接口】
 * 提供三个方法：
 * - preHandle：请求前执行
 * - postHandle：请求后执行（Controller处理完成，视图渲染前）
 * - afterCompletion：请求完成后执行（视图渲染后）
 */
@Component
public class RequestLogInterceptor implements HandlerInterceptor {

    /**
     * 【日志对象】
     * SLF4J提供的日志接口
     * LoggerFactory.getLogger()创建Logger实例
     * 参数是类名，用于在日志中标识来源
     *
     * 【日志级别】
     * - trace：最详细的信息
     * - debug：调试信息
     * - info：普通信息
     * - warn：警告信息
     * - error：错误信息
     */
    private static final Logger logger = LoggerFactory.getLogger(RequestLogInterceptor.class);

    /**
     * 【请求前处理】
     * 在请求到达Controller之前执行
     *
     * 【方法参数】
     * HttpServletRequest request
     *   - HTTP请求对象，包含请求的所有信息
     *   - 可以获取：请求方法、URL、参数、Header等
     *
     * HttpServletResponse response
     *   - HTTP响应对象，用于设置响应信息
     *
     * Object handler
     *   - 目标处理器（Controller方法）
     *   - 可以获取Controller和方法信息
     *
     * 【返回值】
     * boolean
     *   - true：继续执行（放行，请求到达Controller）
     *   - false：中断执行（拦截，请求不会到达Controller）
     *   - 本拦截器始终返回true，只做日志记录
     *
     * 【执行时机】
     * 请求 → preHandle → Controller → postHandle → afterCompletion
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // ===== 获取请求基本信息 =====

        // 获取HTTP方法：GET、POST、PUT、DELETE等
        String method = request.getMethod();

        // 获取请求URI：/api/uav/list 等
        String uri = request.getRequestURI();

        // 获取客户端IP地址（考虑代理情况）
        String remoteAddr = getClientIpAddress(request);

        // 记录请求开始时间，用于计算耗时
        long startTime = System.currentTimeMillis();

        // ===== 将开始时间存入request属性 =====
        // request.setAttribute()可以在请求范围内存储数据
        // 在postHandle和afterCompletion中可以取出使用
        request.setAttribute("startTime", startTime);

        // ===== 打印请求开始日志 =====
        // logger.info()输出INFO级别的日志
        // {}是占位符，会被后面的参数替换
        // 输出格式：>>> 请求开始 | method: GET | uri: /api/uav/list | clientIp: 192.168.1.1
        logger.info(">>> 请求开始 | method: {} | uri: {} | clientIp: {}", method, uri, remoteAddr);

        // 返回true，放行请求
        return true;
    }

    /**
     * 【请求后处理】
     * 在Controller处理完成后执行
     * 在视图渲染之前执行（本项目没有视图，直接返回JSON）
     *
     * 【方法参数】
     * ModelAndView modelAndView
     *   - 视图模型对象（本项目不使用视图，所以通常为null）
     *
     * 【用途】
     * 可以修改ModelAndView，添加额外数据
     * 本拦截器用于计算请求耗时
     */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
        // ===== 从request中取出开始时间 =====
        // request.getAttribute()获取之前存储的数据
        Long startTime = (Long) request.getAttribute("startTime");

        // 判断开始时间是否存在
        if (startTime != null) {
            // ===== 计算请求耗时 =====
            // 当前时间 - 开始时间 = 处理耗时
            long duration = System.currentTimeMillis() - startTime;

            // ===== 打印处理完成日志 =====
            // 输出格式：<<< 请求处理完成 | uri: /api/uav/list | duration: 50ms
            logger.info("<<< 请求处理完成 | uri: {} | duration: {}ms", request.getRequestURI(), duration);
        }
    }

    /**
     * 【请求完成后处理】
     * 在整个请求完成后执行
     * 在视图渲染之后执行
     *
     * 【方法参数】
     * Exception ex
     *   - 如果请求处理过程中抛出异常，会传入此参数
     *   - 如果没有异常，ex为null
     *
     * 【用途】
     * 可以进行资源清理、异常记录等
     * 本拦截器用于记录请求最终状态
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // ===== 获取请求信息 =====
        String uri = request.getRequestURI();

        // 获取HTTP响应状态码
        // 200：成功
        // 400：参数错误
        // 500：服务器错误
        int status = response.getStatus();

        // ===== 根据是否有异常，打印不同日志 =====
        if (ex != null) {
            // 有异常，打印ERROR级别日志
            // 输出格式：!!! 请求异常 | uri: /api/uav/1 | status: 500 | exception: 无人机不存在
            logger.error("!!! 请求异常 | uri: {} | status: {} | exception: {}", uri, status, ex.getMessage());
        } else {
            // 无异常，打印INFO级别日志
            // 输出格式：<<< 请求结束 | uri: /api/uav/list | status: 200
            logger.info("<<< 请求结束 | uri: {} | status: {}", uri, status);
        }
    }

    /**
     * 【获取客户端真实IP地址】
     *
     * 【为什么需要这个方法】
     * 当请求经过代理或负载均衡时，request.getRemoteAddr()获取的是代理的IP
     * 真实的客户端IP会放在特定的Header中
     *
     * 【常见Header】
     * X-Forwarded-For：最常用的，包含客户端IP和代理链
     * Proxy-Client-IP：某些代理使用
     * WL-Proxy-Client-IP：WebLogic代理使用
     * HTTP_CLIENT_IP：某些代理使用
     * HTTP_X_FORWARDED_FOR：某些代理使用
     *
     * 【处理逻辑】
     * 依次检查各个Header，找到第一个有效的IP
     * 如果所有Header都没有，使用request.getRemoteAddr()
     *
     * @param request HTTP请求对象
     * @return 客户端IP地址
     */
    private String getClientIpAddress(HttpServletRequest request) {
        // ===== 尝试从各个Header获取IP =====

        // 首先尝试X-Forwarded-For
        String ip = request.getHeader("X-Forwarded-For");

        // 如果IP为空、空字符串或"unknown"，尝试下一个Header
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }

        // ===== 如果所有Header都没有，使用RemoteAddr =====
        // request.getRemoteAddr()直接获取TCP连接的IP
        // 在没有代理的情况下，这就是客户端IP
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }

        // 返回获取到的IP地址
        return ip;
    }
}