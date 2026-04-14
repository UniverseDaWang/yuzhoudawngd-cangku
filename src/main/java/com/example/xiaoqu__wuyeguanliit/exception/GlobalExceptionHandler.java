package com.example.xiaoqu__wuyeguanliit.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ModelAndView handleException(Exception e) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("error");
        modelAndView.addObject("errorMessage", e.getMessage());
        modelAndView.addObject("errorType", "系统错误");
        System.out.println("Global exception handler caught: " + e.getMessage());
        e.printStackTrace();
        return modelAndView;
    }

    @ExceptionHandler(NullPointerException.class)
    public ModelAndView handleNullPointerException(NullPointerException e) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("error");
        modelAndView.addObject("errorMessage", "系统发生空指针异常");
        modelAndView.addObject("errorType", "空指针异常");
        System.out.println("NullPointerException caught: " + e.getMessage());
        e.printStackTrace();
        return modelAndView;
    }
}
