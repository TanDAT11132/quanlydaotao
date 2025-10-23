package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.TinChiHoanThanh;

@Repository
public interface TinChiHoanThanhRepository extends JpaRepository<TinChiHoanThanh, Long> {
}

