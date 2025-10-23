package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.LoaiTinChi;
import com.example.demo.repository.LoaiTinChiRepository;

import java.util.List;

@Service
public class LoaiTinChiService {
    @Autowired
    private LoaiTinChiRepository repository;

    public List<LoaiTinChi> getAll() {
        return repository.findAll();
    }

    public LoaiTinChi getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy loại tín chỉ với ID: " + id));
    }

    public LoaiTinChi create(LoaiTinChi loaiTinChi) {
        return repository.save(loaiTinChi);
    }

    public LoaiTinChi update(Long id, LoaiTinChi loaiTinChi) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy loại tín chỉ để cập nhật với ID: " + id);
        }
   
        return repository.save(loaiTinChi);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy loại tín chỉ để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
