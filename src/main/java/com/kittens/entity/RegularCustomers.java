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
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author 10160@stud.pgt.su
 */
@Entity
@Table(name = "RegularCustomers")
@NamedQueries({
    @NamedQuery(name = "RegularCustomers.findAll", query = "SELECT r FROM RegularCustomers r"),
    @NamedQuery(name = "RegularCustomers.findByRegularCustomerId", query = "SELECT r FROM RegularCustomers r WHERE r.regularCustomerId = :regularCustomerId"),
    @NamedQuery(name = "RegularCustomers.findByDiscount", query = "SELECT r FROM RegularCustomers r WHERE r.discount = :discount"),
    @NamedQuery(name = "RegularCustomers.findByTotalSpent", query = "SELECT r FROM RegularCustomers r WHERE r.totalSpent = :totalSpent")})
public class RegularCustomers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "regular_customer_id")
    private Integer regularCustomerId;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "discount")
    private BigDecimal discount;
    @Basic(optional = false)
    @Column(name = "total_spent")
    private BigDecimal totalSpent;
    @JoinColumn(name = "customer_id", referencedColumnName = "customer_id")
    @ManyToOne(optional = false)
    private CustomerDetails customerId;

    public RegularCustomers() {
    }

    public RegularCustomers(Integer regularCustomerId) {
        this.regularCustomerId = regularCustomerId;
    }

    public RegularCustomers(Integer regularCustomerId, BigDecimal discount, BigDecimal totalSpent) {
        this.regularCustomerId = regularCustomerId;
        this.discount = discount;
        this.totalSpent = totalSpent;
    }

    public Integer getRegularCustomerId() {
        return regularCustomerId;
    }

    public void setRegularCustomerId(Integer regularCustomerId) {
        this.regularCustomerId = regularCustomerId;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }

    public CustomerDetails getCustomerId() {
        return customerId;
    }

    public void setCustomerId(CustomerDetails customerId) {
        this.customerId = customerId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (regularCustomerId != null ? regularCustomerId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RegularCustomers)) {
            return false;
        }
        RegularCustomers other = (RegularCustomers) object;
        if ((this.regularCustomerId == null && other.regularCustomerId != null) || (this.regularCustomerId != null && !this.regularCustomerId.equals(other.regularCustomerId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.RegularCustomers[ regularCustomerId=" + regularCustomerId + " ]";
    }
    
}
