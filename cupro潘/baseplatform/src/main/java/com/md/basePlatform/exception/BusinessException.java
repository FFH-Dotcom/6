package com.md.basePlatform.exception;

/**
 * 业务异常类
 *
 * 【Exception层的作用】
 * 1. 定义业务相关的异常
 * 2. 用于在Service层抛出业务错误
 * 3. 由GlobalExceptionHandler统一处理
 *
 * 【为什么需要自定义异常】
 * 1. 区分业务异常和系统异常
 * 2. 可以携带业务相关的错误码和信息
 * 3. 便于统一处理和日志记录
 *
 * 【继承RuntimeException】
 * RuntimeException是非检查型异常（unchecked exception）
 * - 不需要在方法上声明throws
 * - 可以在任何地方抛出
 * - Spring事务默认只对RuntimeException回滚
 *
 * 【使用场景】
 * 在Service层检测到业务问题时抛出：
 * - 无人机不存在：throw new BusinessException("无人机不存在")
 * - 参数错误：throw new BusinessException(400, "参数错误")
 */
public class BusinessException extends RuntimeException {

    /**
     * 【错误码】
     * 默认值为500（服务器内部错误）
     * 可以自定义错误码：
     * - 400：参数错误
     * - 404：资源不存在
     * - 500：服务器错误
     *
     * Integer类型，对应Result中的code字段
     */
    private Integer code = 500;

    /**
     * 【单参数构造方法】
     * 只传入错误信息，使用默认错误码500
     *
     * super(message)
     *   - 调用父类RuntimeException的构造方法
     *   - 设置异常的message属性
     *   - message可以通过getMessage()获取
     *
     * 【使用示例】
     * throw new BusinessException("无人机不存在");
     * 结果：code=500, message="无人机不存在"
     *
     * @param message 错误信息
     */
    public BusinessException(String message) {
        // 调用父类构造方法，设置异常信息
        super(message);
    }

    /**
     * 【双参数构造方法】
     * 传入自定义错误码和错误信息
     *
     * 【使用示例】
     * throw new BusinessException(404, "无人机不存在");
     * 结果：code=404, message="无人机不存在"
     *
     * @param code    自定义错误码
     * @param message 错误信息
     */
    public BusinessException(Integer code, String message) {
        // 调用父类构造方法，设置异常信息
        super(message);
        // 设置自定义错误码
        this.code = code;
    }

    /**
     * 获取错误码
     * GlobalExceptionHandler会调用此方法获取错误码
     * 用于构建Result响应
     *
     * @return 错误码
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 设置错误码
     * 一般不需要调用，在构造方法中设置
     *
     * @param code 错误码
     */
    public void setCode(Integer code) {
        this.code = code;
    }
}