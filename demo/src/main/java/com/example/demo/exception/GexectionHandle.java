package com.example.demo.exception;

import java.net.BindException;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.validation.FieldError;
@ControllerAdvice
public class GexectionHandle {
	@ExceptionHandler({IllegalArgumentException.class, RuntimeException.class})
    public String handleIllegalArgumentException(IllegalArgumentException ex, 
                                                 RedirectAttributes redirectAttributes, 
                                                 HttpServletRequest request) {
        redirectAttributes.addFlashAttribute("error", ex.getMessage()); 
        String referer = request.getHeader("Referer"); 
        
        return "redirect:"+referer;
    }
	@ExceptionHandler(AccessDeniedException.class)
    public String handleAccessDeniedException(RedirectAttributes redirectAttributes,HttpServletRequest request) {
        redirectAttributes.addFlashAttribute("error", "Bạn không có quyền thực hiện thao tác này!");
        String referer = request.getHeader("Referer");
        return "redirect:"+referer;
    }

}
