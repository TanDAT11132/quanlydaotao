package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.MonHoc;
import com.example.demo.servieces.MonHocService;

import java.util.List;

@RestController
@RequestMapping("/Apimonhoc")
public class MonHocController {
    @Autowired
    private MonHocService service;

    @GetMapping
    public ResponseEntity<List<MonHoc>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MonHoc> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<MonHoc> create(@RequestBody MonHoc monHoc) {
        return ResponseEntity.ok(service.create(monHoc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MonHoc> update(@PathVariable Long id, @RequestBody MonHoc monHoc) {
        return ResponseEntity.ok(service.update(monHoc));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa môn học thành công với ID: " + id);
    }
}
