package com.example.demo.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ChuyenNganh;

@Repository
public interface ChuyenNganhRepository extends JpaRepository<ChuyenNganh, Long> {
	Page<ChuyenNganh> findAll(Pageable pageable);
	Page<ChuyenNganh> findBytenChuyenNganhContainingIgnoreCase(String tenKhoa, Pageable pageable);
	Page<ChuyenNganh> findByKhoa_idKhoa(Pageable pageable,Long idKhoa);
}
