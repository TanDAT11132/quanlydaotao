package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Table(name = "LichHoc")
@Data
public class LichHoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lich_hoc", nullable = false)
    private Long idLichHoc;

    @ManyToOne
    @JoinColumn(name = "id_mon_hoc", nullable = false)
    private MonHoc monHoc;

    @ManyToOne
    @JoinColumn(name = "id_giang_vien", nullable = false)
    private GiangVien giangVien;

    @ManyToOne
    @JoinColumn(name = "id_phong_hoc", nullable = false)
    private PhongHoc phongHoc;

    @Column(name = "ca_hoc", nullable = false)
    private Integer caHoc;

    @Column(name = "ngay_hoc", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date ngayHoc;

    @Column(name = "ghi_chu", nullable = false)
    private String ghiChu;
}
