package com.md.basePlatform.config;

// ===== 导入必要的类 =====
import com.md.basePlatform.interceptor.RequestLogInterceptor;  // 请求日志拦截器
import org.springframework.context.annotation.Configuration;     // Spring配置类注解
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;  // 拦截器注册器
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;     // Web MVC配置接口

import javax.annotation.Resource;  // 依赖注入注解

/**
 * Web配置类
 *
 * 【Config层的作用】
 * 1. 配置各种框架组件
 * 2. 注册拦截器、过滤器
 * 3. 配置跨域、静态资源等
 *
 * 【注解说明】
 * @Configuration
 *   - 标记这是一个Spring配置类
 *   - Spring会扫描并加载其中的配置
 *   - 类中的@Bean方法会创建Spring管理的Bean
 *
 * 【WebMvcConfigurer接口】
 * Spring MVC提供的配置接口
 * 通过实现此接口可以自定义：
 * - 拦截器（addInterceptors）
 * - 跨域处理（addCorsMappings）
 * - 静态资源处理（addResourceHandlers）
 * - 视图控制器（addViewControllers）
 * - 消息转换器（configureMessageConverters）
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * 【依赖注入】
     * 注入RequestLogInterceptor拦截器
     * 拦截器在interceptor包中定义，使用@Component标注
     *
     * @Resource
     *   - 从Spring容器中注入拦截器实例
     */
    @Resource
    private RequestLogInterceptor requestLogInterceptor;

    /**
     * 【注册拦截器】
     * 实现WebMvcConfigurer接口的addInterceptors方法
     * 用于将自定义拦截器注册到Spring MVC
     *
     * 【拦截器执行顺序】
     * 请求 → 拦截器preHandle → Controller → 拦截器postHandle → 视图渲染 → 拦截器afterCompletion
     *
     * 【方法参数】
     * InterceptorRegistry registry
     *   - 拦截器注册器，用于添加拦截器
     *   - 可以配置拦截路径和排除路径
     *
     * 【配置说明】
     * registry.addInterceptor(requestLogInterceptor)
     *   - 添加RequestLogInterceptor拦截器
     *
     * .addPathPatterns("/api/**")
     *   - 指定拦截的路径
     *   - "/api/**"表示拦截所有/api开头的请求
     *   - **是通配符，匹配任意层级的路径
     *   - 例如：/api/uav、/api/uav/list、/api/uav/1都会被拦截
     *
     * .excludePathPatterns("/api/health")
     *   - 指定排除的路径（不拦截）
     *   - "/api/health"是健康检查接口，不需要打印日志
     *   - 健康检查可能被频繁调用，避免日志过多
     *
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册拦截器
        registry.addInterceptor(requestLogInterceptor)
                // 添加拦截路径：所有/api/**的请求都会经过拦截器
                .addPathPatterns("/api/**")
                // 排除路径：健康检查接口不拦截
                .excludePathPatterns("/api/health");
    }
}