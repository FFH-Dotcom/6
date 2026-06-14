package com.md.basePlatform.domain.vo;

// ===== 导入必要的类 =====
// 无需导入其他类，泛型T是类型参数

/**
 * 通用响应结果封装类（VO - View Object）
 *
 * 【VO的作用】
 * 1. 射视图层（前端）展示的数据
 * 2. 封装API响应的统一格式
 * 3. 所有Controller方法都返回此类型
 *
 * 【统一响应格式的好处】
 * 1. 前端可以统一处理响应
 * 2. 便于错误处理
 * 3. 便于日志记录
 * 4. 便于监控统计
 *
 * 【响应结构】
 * {
 *   "code": 200,        // 状态码
 *   "message": "操作成功", // 提示信息
 *   "data": {...}       // 实际数据
 * }
 *
 * 【泛型T】
 * T是类型参数，表示data字段的具体类型
 * 例如：
 * - Result<Uav>：data是单个无人机对象
 * - Result<List<Uav>>：data是无人机列表
 * - Result<Void>：data为空
 */
public class Result<T> {

    /**
     * 【状态码】
     * HTTP状态码或自定义业务码
     * - 200：成功
     * - 400：参数错误
     * - 500：服务器错误
     */
    private Integer code;

    /**
     * 【提示信息】
     * 对状态码的文字说明
     * 成功时显示"操作成功"
     * 失败时显示具体错误原因
     */
    private String message;

    /**
     * 【数据内容】
     * 泛型T，可以是任意类型
     * - 单个对象：Uav
     * - 列表：List<Uav>
     * - 空：null
     */
    private T data;

    // ===== 构造方法 =====

    /**
     * 【无参构造方法】
     * 用于JSON反序列化时创建对象
     */
    public Result() {
    }

    /**
     * 【双参数构造方法】
     * 用于创建无数据的响应（如错误响应）
     *
     * @param code    状态码
     * @param message 提示信息
     */
    public Result(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 【三参数构造方法】
     * 用于创建包含数据的响应
     *
     * @param code    状态码
     * @param message 提示信息
     * @param data    数据内容
     */
    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // ===== 静态工厂方法 =====
    // 提供便捷的创建方法，避免每次都写new Result(...)

    /**
     * 【成功响应（无数据）】
     * 用于不需要返回数据的操作（如删除）
     *
     * 【静态方法说明】
     * static：静态方法，通过类名调用：Result.success()
     * <T>：泛型方法声明，表示此方法可以使用任意类型T
     *
     * 【使用示例】
     * Result<Void> result = Result.success();
     * 返回：{"code":200, "message":"操作成功", "data":null}
     *
     * @return 成功响应对象
     */
    public static <T> Result<T> success() {
        // 创建状态码200、message="操作成功"的响应
        return new Result<>(200, "操作成功");
    }

    /**
     * 【成功响应（带数据）】
     * 用于需要返回数据的操作（如查询、新增）
     *
     * 【使用示例】
     * Result<Uav> result = Result.success(uav);
     * 返回：{"code":200, "message":"操作成功", "data":{...}}
     *
     * @param data 要返回的数据
     * @return 成功响应对象
     */
    public static <T> Result<T> success(T data) {
        // 创建包含数据的成功响应
        return new Result<>(200, "操作成功", data);
    }

    /**
     * 【成功响应（自定义消息）】
     * 用于需要自定义提示信息的操作
     *
     * 【使用示例】
     * Result<Uav> result = Result.success("新增成功", uav);
     * 返回：{"code":200, "message":"新增成功", "data":{...}}
     *
     * @param message 自定义提示信息
     * @param data    要返回的数据
     * @return 成功响应对象
     */
    public static <T> Result<T> success(String message, T data) {
        // 创建自定义消息的成功响应
        return new Result<>(200, message, data);
    }

    /**
     * 【错误响应（默认状态码）】
     * 用于一般错误，状态码默认500
     *
     * 【使用示例】
     * Result<Void> result = Result.error("无人机不存在");
     * 返回：{"code":500, "message":"无人机不存在", "data":null}
     *
     * @param message 错误提示信息
     * @return 错误响应对象
     */
    public static <T> Result<T> error(String message) {
        // 创建状态码500的错误响应
        return new Result<>(500, message);
    }

    /**
     * 【错误响应（自定义状态码）】
     * 用于需要特定状态码的错误
     *
     * 【使用示例】
     * Result<Void> result = Result.error(400, "参数错误");
     * 返回：{"code":400, "message":"参数错误", "data":null}
     *
     * @param code    自定义状态码
     * @param message 错误提示信息
     * @return 错误响应对象
     */
    public static <T> Result<T> error(Integer code, String message) {
        // 创建自定义状态码的错误响应
        return new Result<>(code, message);
    }

    // ===== Getter和Setter方法 =====

    /**
     * 获取状态码
     * @return 状态码
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 设置状态码
     * @param code 状态码
     */
    public void setCode(Integer code) {
        this.code = code;
    }

    /**
     * 获取提示信息
     * @return 提示信息
     */
    public String getMessage() {
        return message;
    }

    /**
     * 设置提示信息
     * @param message 提示信息
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * 获取数据内容
     * @return 数据内容
     */
    public T getData() {
        return data;
    }

    /**
     * 设置数据内容
     * @param data 数据内容
     */
    public void setData(T data) {
        this.data = data;
    }
}