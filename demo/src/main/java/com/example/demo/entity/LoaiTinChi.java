package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "LoaiTinChi")
@Data
public class LoaiTinChi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_loai_tin_chi", nullable = false)
    private Long idLoaiTinChi;

    @Column(name = "ten_tin_chi", nullable = false)
    private String tenTinChi;
}
