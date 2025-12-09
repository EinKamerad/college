/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author 10160@stud.pgt.su
 */
@Entity
@Table(name = "InsuranceChecks")
@NamedQueries({
    @NamedQuery(name = "InsuranceChecks.findAll", query = "SELECT i FROM InsuranceChecks i"),
    @NamedQuery(name = "InsuranceChecks.findByInsuranceId", query = "SELECT i FROM InsuranceChecks i WHERE i.insuranceId = :insuranceId"),
    @NamedQuery(name = "InsuranceChecks.findByCost", query = "SELECT i FROM InsuranceChecks i WHERE i.cost = :cost")})
public class InsuranceChecks implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "insurance_id")
    private Integer insuranceId;
    @Basic(optional = false)
    @Lob
    @Column(name = "coverage_details")
    private String coverageDetails;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "cost")
    private BigDecimal cost;
    @JoinColumn(name = "sale_item_id", referencedColumnName = "sale_item_id")
    @ManyToOne(optional = false)
    private SaleItems saleItemId;

    public InsuranceChecks() {
    }

    public InsuranceChecks(Integer insuranceId) {
        this.insuranceId = insuranceId;
    }

    public InsuranceChecks(Integer insuranceId, String coverageDetails, BigDecimal cost) {
        this.insuranceId = insuranceId;
        this.coverageDetails = coverageDetails;
        this.cost = cost;
    }

    public Integer getInsuranceId() {
        return insuranceId;
    }

    public void setInsuranceId(Integer insuranceId) {
        this.insuranceId = insuranceId;
    }

    public String getCoverageDetails() {
        return coverageDetails;
    }

    public void setCoverageDetails(String coverageDetails) {
        this.coverageDetails = coverageDetails;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public SaleItems getSaleItemId() {
        return saleItemId;
    }

    public void setSaleItemId(SaleItems saleItemId) {
        this.saleItemId = saleItemId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (insuranceId != null ? insuranceId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof InsuranceChecks)) {
            return false;
        }
        InsuranceChecks other = (InsuranceChecks) object;
        if ((this.insuranceId == null && other.insuranceId != null) || (this.insuranceId != null && !this.insuranceId.equals(other.insuranceId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.InsuranceChecks[ insuranceId=" + insuranceId + " ]";
    }
    
}
