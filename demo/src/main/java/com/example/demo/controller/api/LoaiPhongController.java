package com.example.demo.controller.api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.LoaiPhong;
import com.example.demo.servieces.LoaiPhongService;

import java.util.List;

@RestController
@RequestMapping("/loaiphong")
public class LoaiPhongController {
    @Autowired
    private LoaiPhongService service;

    @GetMapping
    public ResponseEntity<List<LoaiPhong>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoaiPhong> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<LoaiPhong> create(@RequestBody LoaiPhong loaiPhong) {
        return ResponseEntity.ok(service.create(loaiPhong));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoaiPhong> update(@PathVariable Long id, @RequestBody LoaiPhong loaiPhong) {
        return ResponseEntity.ok(service.update(id, loaiPhong));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Xóa loại phòng thành công với ID: " + id);
    }
}
