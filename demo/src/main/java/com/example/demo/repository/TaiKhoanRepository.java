package com.example.demo.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.SinhVien;
import com.example.demo.entity.TaiKhoan;

import java.util.Optional;

@Repository
public interface TaiKhoanRepository extends JpaRepository<TaiKhoan, Integer> {
	Page<TaiKhoan> findAll(Pageable pageable);
    Optional<TaiKhoan> findByTenDangNhap(String tenDangNhap);
    Page<TaiKhoan> findByPhanQuyen_id(Pageable pageable,int id);
}
