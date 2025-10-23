package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.LoaiTinChi;
import com.example.demo.servieces.LoaiTinChiService;

import java.util.List;

@RestController
@RequestMapping("/loaitinchi")
public class LoaiTinChiController {
    @Autowired
    private LoaiTinChiService service;

    @GetMapping
    public ResponseEntity<List<LoaiTinChi>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoaiTinChi> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<LoaiTinChi> create(@RequestBody LoaiTinChi loaiTinChi) {
        return ResponseEntity.ok(service.create(loaiTinChi));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoaiTinChi> update(@PathVariable Long id, @RequestBody LoaiTinChi loaiTinChi) {
        return ResponseEntity.ok(service.update(id, loaiTinChi));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa loại tín chỉ thành công với ID: " + id);
    }
}
