package com.varun.HireHub.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "companies")
public class Company extends BaseEntity{

    @Column(name = "company_name",nullable = false,unique = true,length = 100)
    private String companyName;

    @Column(length = 2000)
    private String description;

    @Column(length = 255)
    private String website;

    @Column(length = 100)
    private String industry;

    @Column(length = 100)
    private String location;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "founded_year")
    private Integer foundedYear;

    @Column(name = "employee_count")
    private Integer employeeCount;


    @Builder.Default
    @Column(nullable = false)
    private boolean active = true;


}
