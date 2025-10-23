package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "SinhVien_LichHoc")
@Data
public class SinhVienLichHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sinh_vien_lich_hoc", nullable = false)
    private Long idSinhVienLichHoc;

    @ManyToOne
    @JoinColumn(name = "id_lich_hoc", nullable = false)
    private LichHoc lichHoc;

    @ManyToOne
    @JoinColumn(name = "id_sinh_vien", nullable = false)
    private SinhVien sinhVien;

    @Column(name = "trang_thai", nullable = false)
    private String trangThai;

    @Column(name = "ghi_chu", nullable = false)
    private String ghiChu;
}
