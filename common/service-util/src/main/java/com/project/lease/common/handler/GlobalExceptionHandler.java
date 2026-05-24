package com.project.lease.common.handler;

import com.project.lease.common.exception.LeaseException;
import com.project.lease.common.result.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @Author:HI
 * @createTime:2025-07-30
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result error(Exception e){
        e.printStackTrace();
        return Result.fail().message("操作失败");
    }

    @ExceptionHandler(LeaseException.class)
    @ResponseBody
    public Result leaseError(LeaseException e){
        e.printStackTrace();
        return Result.fail().message(e.getMessage());
    }
}