package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.SinhVienLichHoc;
import com.example.demo.servieces.SinhVienLichHocService;

import java.util.List;

@RestController
@RequestMapping("/sinhvienlichhoc")
public class SinhVienLichHocController {
    @Autowired
    private SinhVienLichHocService service;

    @GetMapping
    public ResponseEntity<List<SinhVienLichHoc>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SinhVienLichHoc> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<SinhVienLichHoc> create(@RequestBody SinhVienLichHoc sinhVienLichHoc) {
        return ResponseEntity.ok(service.create(sinhVienLichHoc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SinhVienLichHoc> update(@PathVariable Long id, @RequestBody SinhVienLichHoc sinhVienLichHoc) {
        return ResponseEntity.ok(service.update(id, sinhVienLichHoc));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa lịch học của sinh viên thành công với ID: " + id);
    }
}
