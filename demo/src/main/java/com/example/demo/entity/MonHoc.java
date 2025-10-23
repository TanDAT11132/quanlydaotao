package com.example.demo.entity;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "MonHoc")
@Data
public class MonHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mon_hoc", nullable = false)
    private Long idMonHoc;

    @Column(name = "ten_mon_hoc", nullable = false)
    private String tenMonHoc;

    @Column(name = "so_tin_chi", nullable = false)
    private Integer soTinChi;

    @ManyToOne
    @JoinColumn(name = "id_loai_mon", nullable = false)
    private LoaiMonHoc loaiMonHoc;
    @OneToMany(mappedBy = "monHoc", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChuongTrinh> chuongTrinhList;

	public Long getIdMonHoc() {
		return idMonHoc;
	}

	public void setIdMonHoc(Long idMonHoc) {
		this.idMonHoc = idMonHoc;
	}

	public String getTenMonHoc() {
		return tenMonHoc;
	}

	public void setTenMonHoc(String tenMonHoc) {
		this.tenMonHoc = tenMonHoc;
	}

	public Integer getSoTinChi() {
		return soTinChi;
	}

	public void setSoTinChi(Integer soTinChi) {
		this.soTinChi = soTinChi;
	}

	public LoaiMonHoc getLoaiMonHoc() {
		return loaiMonHoc;
	}

	public void setLoaiMonHoc(LoaiMonHoc loaiMonHoc) {
		this.loaiMonHoc = loaiMonHoc;
	}

   
}
