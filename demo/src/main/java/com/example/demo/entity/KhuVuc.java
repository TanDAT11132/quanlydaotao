package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "KhuVuc")
@Data
public class KhuVuc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_khu_vuc", nullable = false)
    private Long idKhuVuc;

    @Column(name = "ten_khu_vuc", nullable = false)
    private String tenKhuVuc;
}
