package com.example.demo.entity;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChuongTrinhId implements Serializable {
	private static final long serialVersionUID = 1L;
    @Column(name = "id_chuyen_nganh")
    private Long idChuyenNganh;

    @Column(name = "id_mon_hoc")
    private Long idMonHoc;

	public Long getIdChuyenNganh() {
		return idChuyenNganh;
	}

	public void setIdChuyenNganh(Long idChuyenNganh) {
		this.idChuyenNganh = idChuyenNganh;
	}

	public Long getIdMonHoc() {
		return idMonHoc;
	}

	public void setIdMonHoc(Long idMonHoc) {
		this.idMonHoc = idMonHoc;
	}

	public ChuongTrinhId(Long idChuyenNganh, Long idMonHoc) {
		super();
		this.idChuyenNganh = idChuyenNganh;
		this.idMonHoc = idMonHoc;
	}
	public ChuongTrinhId() {}
}
