package com.example.testy_s_jardou.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "person")
@Data
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jmeno;

    private String prijmeni;

    private Integer vek;

    private String telefon;
}