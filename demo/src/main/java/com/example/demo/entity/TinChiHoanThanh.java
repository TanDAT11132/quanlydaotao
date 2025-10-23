package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "TinChiHoanThanh")
@Data
public class TinChiHoanThanh {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tin_chi", nullable = false)
    private Long idTinChi;

    @ManyToOne
    @JoinColumn(name = "id_sinh_vien", nullable = false)
    private SinhVien sinhVien;

    @Column(name = "tong_tin_chi_hoan_thanh", nullable = false)
    private Integer tongTinChiHoanThanh;
}
