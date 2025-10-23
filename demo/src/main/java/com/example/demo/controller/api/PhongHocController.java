package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.PhongHoc;
import com.example.demo.servieces.PhongHocService;

import java.util.List;

@RestController
@RequestMapping("/Apiphonghoc")
public class PhongHocController {
    @Autowired
    private PhongHocService service;

    @GetMapping
    public ResponseEntity<List<PhongHoc>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PhongHoc> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<PhongHoc> create(@RequestBody PhongHoc phongHoc) {
        return ResponseEntity.ok(service.create(phongHoc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PhongHoc> update(@PathVariable Long id, @RequestBody PhongHoc phongHoc) {
        return ResponseEntity.ok(service.update(id, phongHoc));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa phòng học thành công với ID: " + id);
    }
}

