package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.LoaiMonHoc;
import com.example.demo.servieces.LoaiMonHocService;

import java.util.List;

@RestController
@RequestMapping("/loaimonhoc")
public class LoaiMonHocController {
    @Autowired
    private LoaiMonHocService service;

    @GetMapping
    public ResponseEntity<List<LoaiMonHoc>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoaiMonHoc> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<LoaiMonHoc> create(@RequestBody LoaiMonHoc loaiMonHoc) {
        return ResponseEntity.ok(service.create(loaiMonHoc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoaiMonHoc> update(@PathVariable Long id, @RequestBody LoaiMonHoc loaiMonHoc) {
        return ResponseEntity.ok(service.update(id, loaiMonHoc));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa loại môn học thành công với ID: " + id);
    }
}

