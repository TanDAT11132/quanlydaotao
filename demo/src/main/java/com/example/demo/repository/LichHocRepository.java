package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.LichHoc;

@Repository
public interface LichHocRepository extends JpaRepository<LichHoc, Long> {
}
