package com.example.demo.entity;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Table(name = "ChuyenNganh",schema = "dbo")
@NoArgsConstructor
@AllArgsConstructor
public class ChuyenNganh {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_chuyen_nganh")
    private Long idChuyenNganh;

    @Column(name = "ten_chuyen_nganh", nullable = false, length = 255)
    private String tenChuyenNganh;

    public Long getIdChuyenNganh() {
		return idChuyenNganh;
	}

	public void setIdChuyenNganh(Long idChuyenNganh) {
		this.idChuyenNganh = idChuyenNganh;
	}

	public String getTenChuyenNganh() {
		return tenChuyenNganh;
	}

	public void setTenChuyenNganh(String tenChuyenNganh) {
		this.tenChuyenNganh = tenChuyenNganh;
	}

	public Khoa getKhoa() {
		return khoa;
	}

	public void setKhoa(Khoa khoa) {
		this.khoa = khoa;
	}
	@ManyToOne
    @JoinColumn(name = "id_khoa", nullable = false)
    private Khoa khoa;
	@OneToMany(mappedBy = "chuyenNganh", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChuongTrinh> chuongTrinhList;

}
