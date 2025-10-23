package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.GiangVien;
import com.example.demo.repository.GiangVienRepository;

import java.util.List;

@Service
public class GiangVienService {
    @Autowired
    private GiangVienRepository giangVienRepository;

    public List<GiangVien> getAllGiangVien() {
        return giangVienRepository.findAll();
    }
    public Page<GiangVien> findAll(Pageable pageable){
    	return giangVienRepository.findAll(pageable);
    }
    public Page<GiangVien> findAllbyidkhoa(Pageable pageable,long idKhoa){
    	return giangVienRepository.findByKhoa_idKhoa(pageable, idKhoa);
    }


    public GiangVien getGiangVienById(Long id) {
        return giangVienRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Giảng viên không tồn tại với ID: " + id));
    }

    public GiangVien create(GiangVien giangVien) {
        return giangVienRepository.save(giangVien);
    }

    public void delete(Long id) {
        if (!giangVienRepository.existsById(id)) {
            throw new RuntimeException("Giảng viên không tồn tại với ID: " + id);
        }
        giangVienRepository.deleteById(id);
    }
    public GiangVien update( GiangVien giangvien) {
        if (!giangVienRepository.existsById(giangvien.getIdGiangVien())) {
            throw new RuntimeException("Không tìm thấy giảng viên để cập nhật với ID: " + giangvien.getIdGiangVien());
        }
        try {
	        return  giangVienRepository.save(giangvien);
	    } catch (DataIntegrityViolationException e) {
	        throw new RuntimeException(e.getMessage());
	    }
    }
	public Page<GiangVien> searchChuyeNganh(String query, Pageable pageable) {
		
		return giangVienRepository.findByhoTenContainingIgnoreCase(query, pageable);
	}
}
