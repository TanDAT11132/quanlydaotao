package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Diem;

@Repository
public interface DiemRepository extends JpaRepository<Diem, Long> {
}
