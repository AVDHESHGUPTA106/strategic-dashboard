package com.dashboard.strategic.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

@Data
@Table(name = "company")
public class Company implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(unique = true, nullable = false)
    private String id;

    @Column(length = 255)
    private String address;

    @Column(name = "created date", nullable = false)
    private Timestamp createdDate;

    @Column(length = 255)
    private String description;

    @Column(name = "investment date")
    private Timestamp investmentDate;

    @Column(name = "is active")
    private byte isActive;

    @Column(name = "last strategy review")
    private Timestamp lastStrategyReview;

    @Column(name = "last updated", nullable = false)
    private Timestamp lastUpdated;

    @Column(length = 255)
    private String logo;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "next strategy review")
    private Timestamp nextStrategyReview;

    @Column(nullable = false)
    private byte parent;

    @Lob
    private String strategy;

    @OneToMany(mappedBy = "company")
    private List<StrategicInitiative> strategicInitiatives;

//    @OneToMany (mappedBy = "company")
//    private List<UserCompany> userCompanies;
}
