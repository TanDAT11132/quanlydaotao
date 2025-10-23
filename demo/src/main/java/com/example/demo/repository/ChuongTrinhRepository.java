package com.example.demo.repository;

import com.example.demo.entity.ChuongTrinh;
import com.example.demo.entity.ChuongTrinhId;
import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.MonHoc;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChuongTrinhRepository extends JpaRepository<ChuongTrinh, ChuongTrinhId> {
    Page<ChuongTrinh> findByChuyenNganh_tenChuyenNganh( String query,Pageable pageable);
    Page<ChuongTrinh> findByMonHoc_tenMonHoc( String query,Pageable pageable);
    Page<ChuongTrinh> findAll(Pageable pageable);
}
