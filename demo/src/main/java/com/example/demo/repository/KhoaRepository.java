package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Khoa;
public interface KhoaRepository extends JpaRepository<Khoa, Long> {
	Page<Khoa> findAll(Pageable pageable);
	Page<Khoa> findByTenKhoaContainingIgnoreCase(String tenKhoa, Pageable pageable);
}
