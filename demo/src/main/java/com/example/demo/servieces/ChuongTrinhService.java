package com.example.demo.servieces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ChuongTrinh;
import com.example.demo.entity.ChuongTrinhId;
import com.example.demo.repository.ChuongTrinhRepository;

@Service
public class ChuongTrinhService {
    @Autowired
    private ChuongTrinhRepository repository;
    
    public Page<ChuongTrinh> findByChuyenNganh(String query, Pageable pageable) {
        return repository.findByChuyenNganh_tenChuyenNganh(query,pageable);
    }
    public Page<ChuongTrinh> getall( Pageable pageable){
    	return repository.findAll(pageable);
    }

    public Page<ChuongTrinh> findByMonHoc(String query, Pageable pageable) {
        return repository.findByMonHoc_tenMonHoc(query,pageable);
    }
    
    public ChuongTrinh create(ChuongTrinh chuongTrinh) {
       try {
            return repository.save(chuongTrinh);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Lỗi khi thêm chương trình: " + e.getMessage());
        }
    }

    public ChuongTrinh update(ChuongTrinh chuongTrinh) {
        return repository.save(chuongTrinh);
    }

    public void delete(ChuongTrinhId id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy chương trình để xóa.");
        }
        repository.deleteById(id);
    }
}
