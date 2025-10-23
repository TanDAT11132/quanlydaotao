package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.TinChiHoanThanh;
import com.example.demo.servieces.TinChiHoanThanhService;

import java.util.List;

@RestController
@RequestMapping("/tinchihotanthanh")
public class TinChiHoanThanhController {
    @Autowired
    private TinChiHoanThanhService service;

    @GetMapping
    public ResponseEntity<List<TinChiHoanThanh>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TinChiHoanThanh> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<TinChiHoanThanh> create(@RequestBody TinChiHoanThanh tinChiHoanThanh) {
        return ResponseEntity.ok(service.create(tinChiHoanThanh));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TinChiHoanThanh> update(@PathVariable Long id, @RequestBody TinChiHoanThanh tinChiHoanThanh) {
        return ResponseEntity.ok(service.update(id, tinChiHoanThanh));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa tín chỉ hoàn thành thành công với ID: " + id);
    }
}
