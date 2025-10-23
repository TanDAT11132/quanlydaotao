package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "LoaiMonHoc")
@Data
public class LoaiMonHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_loai_mon", nullable = false)
    private Long idLoaiMon;

    @Column(name = "ten_loai_mon", nullable = false)
    private String tenLoaiMon;

	public Long getIdLoaiMon() {
		return idLoaiMon;
	}

	public void setIdLoaiMon(Long idLoaiMon) {
		this.idLoaiMon = idLoaiMon;
	}

	public String getTenLoaiMon() {
		return tenLoaiMon;
	}

	public void setTenLoaiMon(String tenLoaiMon) {
		this.tenLoaiMon = tenLoaiMon;
	}
    
}
