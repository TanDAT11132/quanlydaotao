package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.LoaiTinChi;

@Repository
public interface LoaiTinChiRepository extends JpaRepository<LoaiTinChi, Long> {
}
