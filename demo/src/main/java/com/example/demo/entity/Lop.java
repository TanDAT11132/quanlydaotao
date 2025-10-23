package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "Lop")
@Data
public class Lop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lop")
    private Long idLop;

    @Column(name = "ten_lop", nullable = false, length = 255)
    private String tenLop;

    @Column(name = "si_so")
    private Integer siSo;

    public Long getIdLop() {
		return idLop;
	}

	public void setIdLop(Long idLop) {
		this.idLop = idLop;
	}

	public String getTenLop() {
		return tenLop;
	}

	public void setTenLop(String tenLop) {
		this.tenLop = tenLop;
	}

	public Integer getSiSo() {
		return siSo;
	}

	public void setSiSo(Integer siSo) {
		this.siSo = siSo;
	}

	public ChuyenNganh getChuyenNganh() {
		return chuyenNganh;
	}

	public void setChuyenNganh(ChuyenNganh chuyenNganh) {
		this.chuyenNganh = chuyenNganh;
	}

	@ManyToOne
    @JoinColumn(name = "id_chuyen_nganh", nullable = false)
    private ChuyenNganh chuyenNganh;
	
}


