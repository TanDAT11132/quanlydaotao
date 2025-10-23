package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "SinhVien")
@Data
public class SinhVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sinh_vien", nullable = false)
    private Long idSinhVien;

    @Column(name = "ho_ten", nullable = false)
    private String hoTen;

    @Column(name = "ngay_sinh", nullable = false)
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date ngaySinh;

    @Column(name = "gioi_tinh", nullable = false)
    private String gioiTinh;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "so_dien_thoai", nullable = false)
    private String soDienThoai;

    @Column(name = "cccd_cmnd", nullable = false)
    private String cccdCmnd;

    @Column(name = "ngay_nhap_hoc", nullable = false)
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date ngayNhapHoc;

    @Column(name = "trang_thai_hoc_tap", nullable = false)
    private String trangThaiHocTap;

    public Long getIdSinhVien() {
		return idSinhVien;
	}

	public void setIdSinhVien(Long idSinhVien) {
		this.idSinhVien = idSinhVien;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public Date getNgaySinh() {
		return ngaySinh;
	}

	public void setNgaySinh(Date ngaySinh) {
		this.ngaySinh = ngaySinh;
	}

	public String getGioiTinh() {
		return gioiTinh;
	}

	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}

	public String getCccdCmnd() {
		return cccdCmnd;
	}

	public void setCccdCmnd(String cccdCmnd) {
		this.cccdCmnd = cccdCmnd;
	}

	public Date getNgayNhapHoc() {
		return ngayNhapHoc;
	}

	public void setNgayNhapHoc(Date ngayNhapHoc) {
		this.ngayNhapHoc = ngayNhapHoc;
	}

	public String getTrangThaiHocTap() {
		return trangThaiHocTap;
	}

	public void setTrangThaiHocTap(String trangThaiHocTap) {
		this.trangThaiHocTap = trangThaiHocTap;
	}

	public Lop getLop() {
		return lop;
	}

	public void setLop(Lop lop) {
		this.lop = lop;
	}

	@ManyToOne
    @JoinColumn(name = "id_lop", nullable = false)
    private Lop lop;
	@Column(name = "hinh_anh", nullable = true)
	private String hinhanh;

	public String getHinhanh() {
		return hinhanh;
	}

	public void setHinhanh(String hinhanh) {
		this.hinhanh = hinhanh;
	}
	
}

