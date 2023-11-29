package com.cxhan.luban.config.handler;

import com.cxhan.luban.model.response.R;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice(basePackages = "com.cxhan.luban.controller")
public class GlobalExceptionHandler {

    /**
     * 处理自定义异常
     */
    @ExceptionHandler(value = DefinitionException.class)
    @ResponseBody
    public R bizExceptionHandler(DefinitionException e) {
        return R.defineError(e);
    }

    /**
     * 全局默认异常处理
     */
//    @ExceptionHandler(value = Exception.class)
//    @ResponseBody
//    public R exceptionHandler(Exception e) {
//        return R.otherError(e);
//    }
}
