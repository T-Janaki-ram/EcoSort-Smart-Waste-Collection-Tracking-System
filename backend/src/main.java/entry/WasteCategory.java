package com.ecosort.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "waste_categories")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class WasteCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "category_name", nullable = false, unique = true, length = 50)
    private String categoryName;

    @Column(columnDefinition = "TEXT")
    private String description;
}