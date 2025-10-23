package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.KhuVuc;
import com.example.demo.repository.KhuVucRepository;

import java.util.List;

@Service
public class KhuVucService {
    @Autowired
    private KhuVucRepository repository;

    public List<KhuVuc> getAll() {
        return repository.findAll();
    }

    public KhuVuc getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khu vực với ID: " + id));
    }

    public KhuVuc create(KhuVuc khuVuc) {
        return repository.save(khuVuc);
    }

    public KhuVuc update(Long id, KhuVuc khuVuc) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy khu vực để cập nhật với ID: " + id);
        }

        return repository.save(khuVuc);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy khu vực để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}

