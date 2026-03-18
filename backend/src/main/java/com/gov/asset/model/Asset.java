package com.gov.asset.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "assets")
public class Asset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String assetId;

    @Column(nullable = false)
    private String assetName;

    private String clientName;
    private String clientId;
    private String area;
    private String status; // Good, Under Maintenance, Damaged

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
