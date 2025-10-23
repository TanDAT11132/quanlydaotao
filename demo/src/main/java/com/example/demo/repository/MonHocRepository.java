package com.example.demo.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.MonHoc;

@Repository
public interface MonHocRepository extends JpaRepository<MonHoc, Long> {
	Page<MonHoc> findAll(Pageable pageable);
	Page<MonHoc> findBytenMonHocContainingIgnoreCase(String tenmon, Pageable pageable);
}
