package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Khoa;
import com.example.demo.servieces.KhoaService;

import java.util.List;

@RestController
@RequestMapping("/ApiKhoa")
public class KhoaController {
    @Autowired
    private KhoaService service;

    @GetMapping
    public ResponseEntity<List<Khoa>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Khoa> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public String create(@ModelAttribute Khoa khoa, RedirectAttributes redirectAttributes) {
        try {
            Khoa newKhoa = service.create(khoa);
            redirectAttributes.addFlashAttribute("success", "Thêm khoa thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi tạo khoa: " + e.getMessage());
        }
        return "redirect:/Khoa"; 
    }


    @PutMapping("/{id}")
    public ResponseEntity<Khoa> update(@PathVariable Long id, @ModelAttribute Khoa khoa) {
        return ResponseEntity.ok(service.update(khoa));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa khoa thành công với ID: " + id);
    }
}
