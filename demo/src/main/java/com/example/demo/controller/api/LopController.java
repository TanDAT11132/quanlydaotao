package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Lop;
import com.example.demo.servieces.LopService;

import java.util.List;

@RestController
@RequestMapping("/APIlop")
public class LopController {
    @Autowired
    private LopService service;

    @GetMapping
    public ResponseEntity<List<Lop>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lop> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<Lop> create(@RequestBody Lop lop) {
        return ResponseEntity.ok(service.create(lop));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Lop> update(@PathVariable Long id, @RequestBody Lop lop) {
        return ResponseEntity.ok(service.update(lop));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa lớp thành công với ID: " + id);
    }
}
