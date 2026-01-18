package com.increament.emerchants.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "master_product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String ProductId;

    @Column(nullable = false)
    private String product_name;

    @Column(nullable = false)
    private double product_price;

    @Column(nullable = false)
    private String jumlah;

    @Column(nullable = false)
    private String catalog_id;

    @Column(nullable = false)
    private String tgl_produksi;

    @Column(nullable = false)
    private String tgl_kadaluwarsa;

    @Column(nullable = false)
    private String create_date;

    @Column(nullable = false)
    private String modify_date;

    @Column(nullable = false)
    private String size;

}
