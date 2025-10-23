package com.example.demo.repository;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.SinhVienDTO;
import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.Lop;
import com.example.demo.entity.SinhVien;

@Repository
public interface SinhVienRepository extends JpaRepository<SinhVien, Long> {
	Page<SinhVien> findAll(Pageable pageable);
	Page<SinhVien> findByhoTenContainingIgnoreCase(String tenlop, Pageable pageable);
	@Query("SELECT new com.example.demo.dto.SinhVienDTO(s.idSinhVien, s.hoTen) FROM SinhVien s WHERE s.lop.idLop = :idLop")
    List<SinhVienDTO> findSinhVienBylop_idLop(@Param("idLop") Long lopId);
	Page<SinhVien> findByLop_idLop(Pageable pageable,Long idLop);

}
