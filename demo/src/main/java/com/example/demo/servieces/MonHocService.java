package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.MonHoc;
import com.example.demo.repository.MonHocRepository;

import java.util.List;

@Service
public class MonHocService {
    @Autowired
    private MonHocRepository repository;

    public List<MonHoc> getAll() {
        return repository.findAll();
    }

    public MonHoc getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học với ID: " + id));
    }

    public MonHoc create(MonHoc monHoc) {
    	if(monHoc.getTenMonHoc()==null|| monHoc.getTenMonHoc().trim().isEmpty())
    	{
    		throw new IllegalArgumentException("Tên khoa không được để trống");
    	}
    	try {
    		  return repository.save(monHoc);
    	}
    	catch(DataIntegrityViolationException e) {
    		throw new IllegalArgumentException("môn học đã tôn tài");
    	}
      
    }

    public MonHoc update(MonHoc monHoc) {
        if (!repository.existsById(monHoc.getIdMonHoc())) {
            throw new RuntimeException("Không tìm thấy môn học để cập nhật với ID: " + monHoc.getIdMonHoc());
        }
 
        try {
  		  return repository.save(monHoc);
  	}
  	catch(DataIntegrityViolationException e) {
  		throw new IllegalArgumentException("môn học đã tôn tài");
  	}
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy môn học để xóa với ID: " + id);
        }
        repository.deleteById(id);
    }

	public Page<MonHoc> findAll(Pageable pageable) {
		// TODO Auto-generated method stub
		return repository.findAll(pageable);
	}
}
