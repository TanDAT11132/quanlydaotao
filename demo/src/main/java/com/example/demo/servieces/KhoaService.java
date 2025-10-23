package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import com.example.demo.entity.Khoa;
import com.example.demo.repository.KhoaRepository;

import java.util.List;

@Service
public class KhoaService {
    @Autowired
    private KhoaRepository repository;

    public List<Khoa> getAll() {
        return repository.findAll();
    }
    public Page<Khoa> findAll(Pageable pageable)
    {
    	return repository.findAll(pageable);
    }

    public Khoa getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khoa với ID: " + id));
    }
    public Page<Khoa> searchKhoa(String tenKhoa,Pageable pageable){
    	return repository.findByTenKhoaContainingIgnoreCase(tenKhoa,pageable);
    	
    }
    public Khoa create(Khoa khoa) {
    	if(khoa.getTenKhoa()==null|| khoa.getTenKhoa().trim().isEmpty())
    	{
    		throw new IllegalArgumentException("Tên khoa không được để trống");
    	}
    	try {
    		  return repository.save(khoa);
    	}
    	catch(DataIntegrityViolationException e) {
    		throw new IllegalArgumentException("Khoa đã tôn tài");
    	}
      
    }
   

    public Khoa update(Khoa khoa) {
    	 if (!repository.existsById(khoa.getIdKhoa())) {
    	        throw new RuntimeException("Không tìm thấy khoa để cập nhật với ID: " + khoa.getIdKhoa());
    	    }
    	    
    	    try {
    	        return repository.save(khoa);
    	    } catch (DataIntegrityViolationException e) {
    	        throw new RuntimeException("Tên khoa '" + khoa.getTenKhoa() + "' đã tồn tại. Vui lòng nhập tên khác.");
    	    }
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy khoa để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }
}
