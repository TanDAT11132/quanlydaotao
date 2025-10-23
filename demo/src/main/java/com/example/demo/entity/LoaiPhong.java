package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "LoaiPhong")
@Data
public class LoaiPhong {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_loai_phong", nullable = false)
    private Long idLoaiPhong;

    @Column(name = "ten_loai_phong", nullable = false)
    private String tenLoaiPhong;
}
