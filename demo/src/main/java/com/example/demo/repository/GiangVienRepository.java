package com.example.demo.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.GiangVien;

@Repository
public interface GiangVienRepository extends JpaRepository<GiangVien, Long> {
	Page<GiangVien> findAll(Pageable pageable);
	Page<GiangVien> findByhoTenContainingIgnoreCase(String tengv, Pageable pageable);
	Page<GiangVien> findByKhoa_idKhoa(Pageable pageable,long idKhoa);
}
