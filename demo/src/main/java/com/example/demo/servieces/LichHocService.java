package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.LichHoc;
import com.example.demo.repository.LichHocRepository;

import java.util.List;

@Service
public class LichHocService {
    @Autowired
    private LichHocRepository repository;

    public List<LichHoc> getAll() {
        return repository.findAll();
    }

    public LichHoc getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch học với ID: " + id));
    }

    public LichHoc create(LichHoc lichHoc) {
        return repository.save(lichHoc);
    }

    public LichHoc update(Long id, LichHoc lichHoc) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy lịch học để cập nhật với ID: " + id);
        }
  ;
        return repository.save(lichHoc);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy lịch học để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
