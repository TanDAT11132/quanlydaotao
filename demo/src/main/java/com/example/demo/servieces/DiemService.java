package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Diem;
import com.example.demo.repository.DiemRepository;

import java.util.List;

@Service
public class DiemService {
    @Autowired
    private DiemRepository repository;

    public List<Diem> getAll() {
        return repository.findAll();
    }

    public Diem getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy điểm với ID: " + id));
    }

    public Diem create(Diem diem) {
        return repository.save(diem);
    }

    public Diem update(Long id, Diem diem) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy điểm để cập nhật với ID: " + id);
        }

        return repository.save(diem);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy điểm để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
