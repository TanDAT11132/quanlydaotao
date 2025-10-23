package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Diem")
@Data
public class Diem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_diem", nullable = false)
    private Long idDiem;

    @ManyToOne
    @JoinColumn(name = "id_sinh_vien", nullable = false)
    private SinhVien sinhVien;

    @ManyToOne
    @JoinColumn(name = "id_mon_hoc", nullable = false)
    private MonHoc monHoc;

    @Column(name = "diem_chuyen_can", nullable = false)
    private Double diemChuyenCan;

    @Column(name = "diem_giua_ky", nullable = false)
    private Double diemGiuaKy;

    @Column(name = "diem_cuoi_ky", nullable = false)
    private Double diemCuoiKy;

    @Column(name = "diem_tong_ket", nullable = false)
    private Double diemTongKet;
}

