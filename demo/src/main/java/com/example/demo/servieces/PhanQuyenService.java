package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.PhanQuyen;
import com.example.demo.repository.PhanQuyenRepository;

import java.util.List;

@Service
public class PhanQuyenService {

    @Autowired
    private PhanQuyenRepository phanQuyenRepository;

    public List<PhanQuyen> getAllRoles() {
        return  phanQuyenRepository.findAll();
    }

    public PhanQuyen getRoleById(Integer id) {
        return phanQuyenRepository.findById(id)
        		.orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với id: " + id));
    }

    public PhanQuyen saveRole(PhanQuyen phanQuyen) {
        return phanQuyenRepository.save(phanQuyen);
    }

    public void deleteRole(Integer id) {
        phanQuyenRepository.deleteById(id);
    }
}
