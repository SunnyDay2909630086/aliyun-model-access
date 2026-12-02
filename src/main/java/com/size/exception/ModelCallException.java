package com.size.exception;

/**
 * 模型调用异常：封装调用大模型过程中的各类失败（网络、鉴权、模型返回为空等）。
 */
public class ModelCallException extends RuntimeException {

    public ModelCallException(String message) {
        super(message);
    }

    public ModelCallException(String message, Throwable cause) {
        super(message, cause);
    }
}
