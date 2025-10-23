package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ChuongTrinh", schema = "dbo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChuongTrinh {

	 @EmbeddedId
    private ChuongTrinhId id;

    public ChuongTrinhId getId() {
	return id;
	}

	public void setId(ChuongTrinhId id) {
		this.id = id;
	}

		@ManyToOne
	    @MapsId("idChuyenNganh")
	    @JoinColumn(name = "id_chuyen_nganh", nullable = false)
	    private ChuyenNganh chuyenNganh;

	    @ManyToOne
	    @MapsId("idMonHoc")
	    @JoinColumn(name = "id_mon_hoc", nullable = false)
	    private MonHoc monHoc;

    @Column(name = "hoc_ky", nullable = false)
    private int hocKy;

	public ChuyenNganh getChuyenNganh() {
		return chuyenNganh;
	}

	public void setChuyenNganh(ChuyenNganh chuyenNganh) {
		this.chuyenNganh = chuyenNganh;
	}

	public MonHoc getMonHoc() {
		return monHoc;
	}

	public void setMonHoc(MonHoc monHoc) {
		this.monHoc = monHoc;
	}

	public int getHocKy() {
		return hocKy;
	}

	public void setHocKy(int hocKy) {
		this.hocKy = hocKy;
	}
    
}
