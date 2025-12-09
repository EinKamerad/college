/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author 10160@stud.pgt.su
 */
@Entity
@Table(name = "SaleItems")
@NamedQueries({
    @NamedQuery(name = "SaleItems.findAll", query = "SELECT s FROM SaleItems s"),
    @NamedQuery(name = "SaleItems.findBySaleItemId", query = "SELECT s FROM SaleItems s WHERE s.saleItemId = :saleItemId"),
    @NamedQuery(name = "SaleItems.findByQuantity", query = "SELECT s FROM SaleItems s WHERE s.quantity = :quantity"),
    @NamedQuery(name = "SaleItems.findByPriceAtSale", query = "SELECT s FROM SaleItems s WHERE s.priceAtSale = :priceAtSale")})
public class SaleItems implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "sale_item_id")
    private Integer saleItemId;
    @Basic(optional = false)
    @Column(name = "quantity")
    private int quantity;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "price_at_sale")
    private BigDecimal priceAtSale;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "saleItemId")
    private Collection<InsuranceChecks> insuranceChecksCollection;
    @JoinColumn(name = "component_id", referencedColumnName = "component_id")
    @ManyToOne(optional = false)
    private Components componentId;
    @JoinColumn(name = "sale_id", referencedColumnName = "sale_id")
    @ManyToOne(optional = false)
    private Sales saleId;

    public SaleItems() {
    }

    public SaleItems(Integer saleItemId) {
        this.saleItemId = saleItemId;
    }

    public SaleItems(Integer saleItemId, int quantity, BigDecimal priceAtSale) {
        this.saleItemId = saleItemId;
        this.quantity = quantity;
        this.priceAtSale = priceAtSale;
    }

    public Integer getSaleItemId() {
        return saleItemId;
    }

    public void setSaleItemId(Integer saleItemId) {
        this.saleItemId = saleItemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPriceAtSale() {
        return priceAtSale;
    }

    public void setPriceAtSale(BigDecimal priceAtSale) {
        this.priceAtSale = priceAtSale;
    }

    public Collection<InsuranceChecks> getInsuranceChecksCollection() {
        return insuranceChecksCollection;
    }

    public void setInsuranceChecksCollection(Collection<InsuranceChecks> insuranceChecksCollection) {
        this.insuranceChecksCollection = insuranceChecksCollection;
    }

    public Components getComponentId() {
        return componentId;
    }

    public void setComponentId(Components componentId) {
        this.componentId = componentId;
    }

    public Sales getSaleId() {
        return saleId;
    }

    public void setSaleId(Sales saleId) {
        this.saleId = saleId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (saleItemId != null ? saleItemId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SaleItems)) {
            return false;
        }
        SaleItems other = (SaleItems) object;
        if ((this.saleItemId == null && other.saleItemId != null) || (this.saleItemId != null && !this.saleItemId.equals(other.saleItemId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.SaleItems[ saleItemId=" + saleItemId + " ]";
    }
    
}
