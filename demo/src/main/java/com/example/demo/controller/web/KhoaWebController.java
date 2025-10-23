package com.example.demo.controller.web;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

import com.example.demo.entity.Khoa;
import com.example.demo.servieces.KhoaService;




@Controller
@RequestMapping("/Khoa")
public class KhoaWebController {
    @Autowired
    private KhoaService service;


    @GetMapping
    public String showKhoa( Model model, @RequestParam(name = "page",defaultValue = "1") int page) {
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<Khoa> Khoa= service.findAll(pageable);
    	model.addAttribute("DsKhoa",Khoa.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", Khoa.getTotalPages());
    	model.addAttribute("pageName","Khoa"); 
        return "QLSV";
    }
    @GetMapping("/search")
    public String findName(Model model,@RequestParam(name = "query", required = false) String query
    						,@RequestParam(name="page",defaultValue = "1") int page) {
    	System.out.println(query);
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<Khoa> Khoa= service.searchKhoa(query, pageable);
    	model.addAttribute("DsKhoa",Khoa.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", Khoa.getTotalPages());
    	model.addAttribute("query", query);
    	model.addAttribute("pageName","Khoa");
    	return "QLSV";
    }

    @PostMapping
    public String create(@ModelAttribute Khoa khoa, RedirectAttributes redirectAttributes) {
    			System.out.println("############");
            service.create(khoa);
            redirectAttributes.addFlashAttribute("success", "Thêm khoa thành công!");
        return "redirect:/Khoa";
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/update")
    public String update(@ModelAttribute Khoa khoa, RedirectAttributes redirectAttributes) {
        try {
            service.update(khoa);
            redirectAttributes.addFlashAttribute("success", "Cập nhật khoa thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi cập nhật khoa: " + e.getMessage());
        }
        return "redirect:/Khoa";
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            service.delete(id);
            redirectAttributes.addFlashAttribute("success", "Xóa khoa thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa khoa: " + e.getMessage());
        }
        return "redirect:/Khoa";
    }
}

