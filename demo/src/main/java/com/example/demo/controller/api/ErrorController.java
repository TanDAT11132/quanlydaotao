package com.example.demo.controller.api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/error")
public class ErrorController {

    @GetMapping("/403")
    public String accessDenied(RedirectAttributes redirectAttributes,HttpServletRequest request) {
        redirectAttributes.addFlashAttribute("error", "Bạn không có quyền truy cập!");
        String referer = request.getHeader("Referer");
        return "redirect:"+referer;
    }
    @GetMapping("/405")
    public String accessDenie(RedirectAttributes redirectAttributes,HttpServletRequest request) {
        redirectAttributes.addFlashAttribute("error", "Bạn không có quyền truy cập!");
        String referer = request.getHeader("Referer");
        return "redirect:"+referer;
    }
}
