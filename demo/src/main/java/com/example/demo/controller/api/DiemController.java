package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Diem;
import com.example.demo.servieces.DiemService;

import java.util.List;

@RestController
@RequestMapping("/diem")
public class DiemController {
    @Autowired
    private DiemService service;

    @GetMapping
    public ResponseEntity<List<Diem>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Diem> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<Diem> create(@RequestBody Diem diem) {
        return ResponseEntity.ok(service.create(diem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Diem> update(@PathVariable Long id, @RequestBody Diem diem) {
        return ResponseEntity.ok(service.update(id, diem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa điểm thành công với ID: " + id);
    }
}
