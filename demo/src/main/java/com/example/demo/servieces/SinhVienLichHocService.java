package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.SinhVienLichHoc;
import com.example.demo.repository.SinhVienLichHocRepository;

import java.util.List;

@Service
public class SinhVienLichHocService {
    @Autowired
    private SinhVienLichHocRepository repository;

    public List<SinhVienLichHoc> getAll() {
        return repository.findAll();
    }

    public SinhVienLichHoc getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lịch học của sinh viên với ID: " + id));
    }

    public SinhVienLichHoc create(SinhVienLichHoc sinhVienLichHoc) {
        return repository.save(sinhVienLichHoc);
    }

    public SinhVienLichHoc update(Long id, SinhVienLichHoc sinhVienLichHoc) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy lịch học của sinh viên để cập nhật với ID: " + id);
        }
       
        return repository.save(sinhVienLichHoc);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy lịch học của sinh viên để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
