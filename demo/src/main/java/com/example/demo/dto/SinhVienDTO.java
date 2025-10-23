package com.example.demo.dto;

public class SinhVienDTO {
			
	private Long idSinhVien;
    private String hoTen;

    public SinhVienDTO(Long maSinhVien, String hoTen) {
        this.idSinhVien = maSinhVien;
        this.hoTen = hoTen;
    }

    public Long getMaSinhVien() {
        return idSinhVien;
    }

    public void setMaSinhVien(Long maSinhVien) {
        this.idSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
}
