package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SinhVienDTO;
import com.example.demo.entity.SinhVien;
import com.example.demo.repository.SinhVienRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SinhVienService {
    @Autowired
    private SinhVienRepository repository;

    public List<SinhVien> getAll() {
        return repository.findAll();
    }

    public SinhVien getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với ID: " + id));
    }
    public List<SinhVienDTO> findSinhVinenByLopid(long idLop) {
    	return repository.findSinhVienBylop_idLop(idLop);
    }
    public Page<SinhVien> search(String tenlop, Pageable pageable){
    	
    	return repository.findByhoTenContainingIgnoreCase(tenlop, pageable);
    }

    public SinhVien create(SinhVien sinhVien) {
        return repository.save(sinhVien);
    }

    public SinhVien update(Long id, SinhVien sinhVien) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sinh viên để cập nhật với ID: " + id);
        }
        return repository.save(sinhVien);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sinh viên để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }

	public Page<SinhVien> findAll(Pageable pageable) {
		
		return repository.findAll(pageable);
	}
public Page<SinhVien> findAllbyidlop(Pageable pageable,Long idLop) {
		
		return repository.findByLop_idLop(pageable, idLop);
	}
	
	
}
