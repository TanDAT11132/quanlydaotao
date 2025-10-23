package com.example.demo.controller.web;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class ErrorUrl implements ErrorController {

    @GetMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());

            if (statusCode == HttpStatus.NOT_FOUND.value()) {
                model.addAttribute("message", "Oops! Trang bạn tìm kiếm không tồn tại.");
                return "405"; // Hiển thị giao diện error-404.html
            }
        }
        
        model.addAttribute("message", "Đã có lỗi xảy ra. Vui lòng thử lại!");
        return "error"; // Trang lỗi chung
    }
}

