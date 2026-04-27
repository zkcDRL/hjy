package com.hjycommunity.common.core.exception;

import com.hjycommunity.common.core.domain.BaseResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 * @author spikeCong
 * @date 2023/3/1
 **/
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseException.class)
//    @ResponseBody 这个注解是多余的
    public BaseResponse baseExceptionHandler(BaseException e){

        return BaseResponse.fail(e.getDefaultMessage());
    }

    /**
     * 业务异常处理
     */
    @ExceptionHandler(CustomException.class)
    public BaseResponse businessException(CustomException e){

        return BaseResponse.fail(e.getCode()+"",e.getMsg(),e.isSuccess());
    }
}
