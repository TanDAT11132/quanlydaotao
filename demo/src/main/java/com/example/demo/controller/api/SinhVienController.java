package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.SinhVien;
import com.example.demo.servieces.SinhVienService;

import java.util.List;

@RestController
@RequestMapping("/Apisinhvien")
public class SinhVienController {
    @Autowired
    private SinhVienService service;

    @GetMapping
    public ResponseEntity<List<SinhVien>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SinhVien> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<SinhVien> create(@RequestBody SinhVien sinhVien) {
        return ResponseEntity.ok(service.create(sinhVien));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SinhVien> update(@PathVariable Long id, @RequestBody SinhVien sinhVien) {
        return ResponseEntity.ok(service.update(id, sinhVien));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa sinh viên thành công với ID: " + id);
    }
}
