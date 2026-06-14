package com.md.basePlatform.exception;

// ===== 导入必要的类 =====
import com.md.basePlatform.domain.vo.Result;  // 统一响应结果类
import org.slf4j.Logger;                // SLF4J日志接口
import org.slf4j.LoggerFactory;         // SLF4J日志工厂
import org.springframework.http.HttpStatus;  // HTTP状态码枚举
import org.springframework.validation.BindException;  // 参数绑定异常
import org.springframework.web.bind.MethodArgumentNotValidException;  // 参数校验异常
import org.springframework.web.bind.annotation.ExceptionHandler;  // 异常处理方法注解
import org.springframework.web.bind.annotation.ResponseStatus;    // HTTP状态码注解
import org.springframework.web.bind.annotation.RestControllerAdvice; // REST控制器增强注解

/**
 * 全局异常处理器
 *
 * 【Exception层的作用】
 * 1. 统一处理所有Controller抛出的异常
 * 2. 将异常转换为统一的响应格式
 * 3. 记录异常日志
 * 4. 避免异常直接暴露给前端
 *
 * 【注解说明】
 * @RestControllerAdvice
 *   = @ControllerAdvice + @ResponseBody
 *   - @ControllerAdvice：控制器增强，可以拦截所有Controller的异常
 *   - @ResponseBody：返回值直接作为响应体（转为JSON）
 *   - 会自动应用到所有@RestController标注的类
 *
 * 【异常处理流程】
 * 1. Controller抛出异常
 * 2. Spring捕获异常
 * 3. 根据异常类型找到匹配的@ExceptionHandler方法
 * 4. 执行异常处理方法
 * 5. 返回统一格式的错误响应
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 【日志对象】
     * 用于记录异常日志
     */
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 【处理业务异常】
     *
     * 【注解说明】
     * @ExceptionHandler(BusinessException.class)
     *   - 指定要处理的异常类型
     *   - 当Controller抛出BusinessException时，此方法会被调用
     *   - 可以处理多个异常类型：@ExceptionHandler({Ex1.class, Ex2.class})
     *
     * @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
     *   - 设置HTTP响应状态码
     *   - HttpStatus.INTERNAL_SERVER_ERROR = 500
     *   - 表示服务器内部错误
     *
     * 【处理逻辑】
     * 1. 记录异常日志
     * 2. 返回包含错误信息的Result对象
     *
     * @param e 业务异常对象
     * @return 错误响应
     */
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleBusinessException(BusinessException e) {
        // 记录ERROR级别日志，包含异常信息
        logger.error("业务异常: {}", e.getMessage());

        // 返回错误响应
        // e.getCode()：业务异常的状态码（默认500）
        // e.getMessage()：异常信息（如"无人机不存在")
        return Result.error(e.getCode(), e.getMessage());
    }

    /**
     * 【处理参数校验异常】
     *
     * 【触发场景】
     * Controller方法使用@Validated校验参数
     * 当参数不符合校验规则时抛出此异常
     * 例如：@NotBlank校验的字段为空
     *
     * 【注解说明】
     * @ResponseStatus(HttpStatus.BAD_REQUEST)
     *   - HttpStatus.BAD_REQUEST = 400
     *   - 表示客户端请求参数错误
     *
     * 【异常信息获取】
     * e.getBindingResult()：获取校验结果
     * .getFieldError()：获取第一个校验失败的字段
     * .getDefaultMessage()：获取校验注解中定义的message
     *
     * @param e 参数校验异常
     * @return 错误响应
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleValidationException(MethodArgumentNotValidException e) {
        // ===== 获取校验失败的具体信息 =====
        // e.getBindingResult()：获取绑定结果，包含所有校验错误
        // .getFieldError()：获取第一个字段错误
        // .getDefaultMessage()：获取错误消息（如"名称不能为空")
        String message = e.getBindingResult().getFieldError().getDefaultMessage();

        // 记录ERROR级别日志
        logger.error("参数校验异常: {}", message);

        // 返回400错误响应，包含具体的校验错误信息
        return Result.error(400, message);
    }

    /**
     * 【处理参数绑定异常】
     *
     * 【触发场景】
     * 当请求参数无法绑定到方法参数时抛出
     * 例如：期望Long类型，但传入字符串"abc"
     *
     * 【与MethodArgumentNotValidException的区别】
     * - MethodArgumentNotValidException：@Validated校验失败
     * - BindException：参数类型转换失败
     *
     * @param e 绑定异常
     * @return 错误响应
     */
    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleBindException(BindException e) {
        // 获取绑定失败的具体信息
        String message = e.getBindingResult().getFieldError().getDefaultMessage();

        // 记录ERROR级别日志
        logger.error("绑定异常: {}", message);

        // 返回400错误响应
        return Result.error(400, message);
    }

    /**
     * 【处理所有未捕获的异常】
     *
     * 【触发场景】
     * 当Controller抛出的异常没有被其他@ExceptionHandler处理时
     * 此方法会捕获所有剩余异常
     * 作为兜底的异常处理
     *
     * 【注解说明】
     * @ExceptionHandler(Exception.class)
     *   - Exception是所有异常的父类
     *   - 会捕获所有未被特定处理器处理的异常
     *
     * 【处理逻辑】
     * 1. 记录完整的异常堆栈（便于排查问题）
     * 2. 返回通用错误响应（不暴露具体错误信息）
     *
     * 【为什么不返回具体错误】
     * 未知异常可能包含敏感信息
     * 直接返回给前端可能存在安全风险
     * 所以返回通用的"系统内部错误"
     *
     * @param e 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleException(Exception e) {
        // 记录ERROR级别日志，包含完整堆栈
        // logger.error("message", e)会打印异常的完整堆栈信息
        logger.error("系统异常", e);

        // 返回通用错误响应
        // 不返回具体错误信息，避免暴露敏感信息
        return Result.error("系统内部错误");
    }
}