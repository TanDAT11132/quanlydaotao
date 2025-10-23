package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.repository.ChuyenNganhRepository;

import java.util.List;

@Service
public class ChuyenNganhService {
    @Autowired
    private ChuyenNganhRepository repository;

    public List<ChuyenNganh> getAll() {
        return  repository.findAll();
    }
    public Page<ChuyenNganh>findAll(Pageable pageable)
    {
    	return repository.findAll(pageable);
    }
    
    public Page<ChuyenNganh>findAllbtidkhoa(Pageable pageable,Long idKhoa)
    {
    	return repository.findByKhoa_idKhoa(pageable, idKhoa);
    }
    public ChuyenNganh getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyên ngành với ID: " + id));
    }
    public Page<ChuyenNganh>searchChuyeNganh(String tencn,Pageable pageable){
    	return repository.findBytenChuyenNganhContainingIgnoreCase(tencn, pageable);
    }
    public ChuyenNganh create(ChuyenNganh chuyenNganh) {
    	
    	if(chuyenNganh.getTenChuyenNganh()==null||chuyenNganh.getTenChuyenNganh().isEmpty())
    	{
    		throw new IllegalArgumentException("Tên Chuyên Ngành không được để trống");
    	}
    	try {
    		return repository.save(chuyenNganh);
    	}
    	catch(DataIntegrityViolationException e){
    		System.out.println(chuyenNganh.getTenChuyenNganh()+" ,"+chuyenNganh.getKhoa().getIdKhoa());
    		throw new IllegalArgumentException("Tên Chuyên Ngành đã tồn tại");
    	}
        
    }

    public ChuyenNganh update( ChuyenNganh chuyenNganh) {
        if (!repository.existsById(chuyenNganh.getIdChuyenNganh())) {
            throw new RuntimeException("Không tìm thấy chuyên ngành để cập nhật với ID: " + chuyenNganh.getIdChuyenNganh());
        }
        try {
	        return repository.save(chuyenNganh);
	    } catch (DataIntegrityViolationException e) {
	        throw new RuntimeException("Tên chuyên nganh '" + chuyenNganh.getTenChuyenNganh() + "' đã tồn tại. Vui lòng nhập tên khác.");
	    }
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy chuyên ngành để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }

}
