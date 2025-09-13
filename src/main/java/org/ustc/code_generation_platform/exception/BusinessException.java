package org.ustc.code_generation_platform.exception;

import lombok.Data;

@Data
public class BusinessException extends RuntimeException {

    /**
     * 错误码
     */
    private final int code;

    public int getCode() {
        return code;
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

/**
 * Constructs a new business exception with the specified error code and message.
 *
 * @param errorCode the error code that describes the exception
 * @param message the detail message that explains the exception
 */
    public BusinessException(ErrorCode errorCode, String message) {
    // Call the parent class constructor with the message
        super(message);
    // Set the error code from the provided ErrorCode object
        this.code = errorCode.getCode();
    }
}
