package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.TinChiHoanThanh;
import com.example.demo.repository.TinChiHoanThanhRepository;

import java.util.List;

@Service
public class TinChiHoanThanhService {
    @Autowired
    private TinChiHoanThanhRepository repository;

    public List<TinChiHoanThanh> getAll() {
        return repository.findAll();
    }

    public TinChiHoanThanh getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tín chỉ hoàn thành với ID: " + id));
    }

    public TinChiHoanThanh create(TinChiHoanThanh tinChiHoanThanh) {
        return repository.save(tinChiHoanThanh);
    }

    public TinChiHoanThanh update(Long id, TinChiHoanThanh tinChiHoanThanh) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy tín chỉ hoàn thành để cập nhật với ID: " + id);
        }
        return repository.save(tinChiHoanThanh);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy tín chỉ hoàn thành để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
