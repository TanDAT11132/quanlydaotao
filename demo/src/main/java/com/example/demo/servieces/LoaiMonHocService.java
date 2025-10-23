package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.LoaiMonHoc;
import com.example.demo.repository.LoaiMonHocRepository;

import java.util.List;

@Service
public class LoaiMonHocService {
    @Autowired
    private LoaiMonHocRepository repository;

    public List<LoaiMonHoc> getAll() {
        return repository.findAll();
    }

    public LoaiMonHoc getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy loại môn học với ID: " + id));
    }

    public LoaiMonHoc create(LoaiMonHoc loaiMonHoc) {
        return repository.save(loaiMonHoc);
    }

    public LoaiMonHoc update(Long id, LoaiMonHoc loaiMonHoc) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy loại môn học để cập nhật với ID: " + id);
        }

        return repository.save(loaiMonHoc);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy loại môn học để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
