package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.PhongHoc;
import com.example.demo.repository.PhongHocRepository;

import java.util.List;

@Service
public class PhongHocService {
    @Autowired
    private PhongHocRepository repository;

    public List<PhongHoc> getAll() {
        return repository.findAll();
    }

    public PhongHoc getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng học với ID: " + id));
    }

    public PhongHoc create(PhongHoc phongHoc) {
        return repository.save(phongHoc);
    }

    public PhongHoc update(Long id, PhongHoc phongHoc) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy phòng học để cập nhật với ID: " + id);
        }

        return repository.save(phongHoc);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy phòng học để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
