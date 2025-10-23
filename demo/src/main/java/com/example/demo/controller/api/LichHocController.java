package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.LichHoc;
import com.example.demo.servieces.LichHocService;

import java.util.List;

@RestController
@RequestMapping("/apilichhoc")
public class LichHocController {
    @Autowired
    private LichHocService service;

    @GetMapping
    public ResponseEntity<List<LichHoc>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LichHoc> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<LichHoc> create(@RequestBody LichHoc lichHoc) {
        return ResponseEntity.ok(service.create(lichHoc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LichHoc> update(@PathVariable Long id, @RequestBody LichHoc lichHoc) {
        return ResponseEntity.ok(service.update(id, lichHoc));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa lịch học thành công với ID: " + id);
    }
}
