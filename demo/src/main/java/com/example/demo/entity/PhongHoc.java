package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "PhongHoc")
@Data
public class PhongHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_phong_hoc", nullable = false)
    private Long idPhongHoc;

    @Column(name = "ten_phong_hoc", nullable = false)
    private String tenPhongHoc;

    @Column(name = "suc_chua", nullable = false)
    private Integer sucChua;

    @Column(name = "ghi_chu", nullable = false)
    private String ghiChu;

    @ManyToOne
    @JoinColumn(name = "id_loai_phong", nullable = false)
    private LoaiPhong loaiPhong;

    @ManyToOne
    @JoinColumn(name = "id_khu_vuc", nullable = false)
    private KhuVuc khuVuc;
}
