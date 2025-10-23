package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.Lop;
import com.example.demo.repository.LopRepository;

import java.util.List;

@Service
public class LopService {
    @Autowired
    private LopRepository repository;

    public List<Lop> getAll() {
        return repository.findAll();
    }

    public Lop getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy lớp với ID: " + id));
    }
    public Page<Lop>searchChuyeNganh(String tenlop,Pageable pageable){
    	return repository.findBytenLopContainingIgnoreCase(tenlop, pageable);
    }
    public Page<Lop>findAll(Pageable pageable)
    {
    	return repository.findAll(pageable);
    }
    public Page<Lop>findAllbyudchuyennganh(Pageable pageable,Long idChuyenNganh)
    {
    	return repository.findByChuyenNganh_idChuyenNganh(pageable, idChuyenNganh);
    }
    public Lop create(Lop lop) {
    	if(lop.getTenLop()==null||lop.getTenLop().isEmpty())
    	{
    		throw new IllegalArgumentException("Tên Chuyên Ngành không được để trống");
    	}
    	try {
    		return repository.save(lop);
    	}
    	catch(DataIntegrityViolationException e){
    		throw new IllegalArgumentException("Tên lớp đã tồn tại");
    	}
    }

    public Lop update(Lop lop) {
        if (!repository.existsById(lop.getIdLop())) {
            throw new RuntimeException("Không tìm thấy lớp để cập nhật với ID: " + lop.getIdLop());
        }
        try {
	        return repository.save(lop);
	    } catch (DataIntegrityViolationException e) {
	        throw new RuntimeException("Tên lớp '" + lop.getTenLop() + "' đã tồn tại. Vui lòng nhập tên khác.");
	    }
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy lớp để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
