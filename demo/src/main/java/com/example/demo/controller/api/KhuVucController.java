package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.KhuVuc;
import com.example.demo.servieces.KhuVucService;

import java.util.List;

@RestController
@RequestMapping("/khuvuc")
public class KhuVucController {
    @Autowired
    private KhuVucService service;

    @GetMapping
    public ResponseEntity<List<KhuVuc>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KhuVuc> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<KhuVuc> create(@RequestBody KhuVuc khuVuc) {
        return ResponseEntity.ok(service.create(khuVuc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KhuVuc> update(@PathVariable Long id, @RequestBody KhuVuc khuVuc) {
        return ResponseEntity.ok(service.update(id, khuVuc));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa khu vực thành công với ID: " + id);
    }
}
