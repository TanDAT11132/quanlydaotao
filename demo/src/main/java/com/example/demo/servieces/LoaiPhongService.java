package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.LoaiPhong;
import com.example.demo.repository.LoaiPhongRepository;

import java.util.List;

@Service
public class LoaiPhongService {
    @Autowired
    private LoaiPhongRepository repository;

    public List<LoaiPhong> getAll() {
        return repository.findAll();
    }

    public LoaiPhong getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy loại phòng với ID: " + id));
    }

    public LoaiPhong create(LoaiPhong loaiPhong) {
        return repository.save(loaiPhong);
    }

    public LoaiPhong update(Long id, LoaiPhong loaiPhong) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy loại phòng để cập nhật với ID: " + id);
        }
     
        return repository.save(loaiPhong);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy loại phòng để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
