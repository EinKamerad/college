/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author 10160@stud.pgt.su
 */
@Entity
@Table(name = "Components")
@NamedQueries({
    @NamedQuery(name = "Components.findAll", query = "SELECT c FROM Components c"),
    @NamedQuery(name = "Components.findByComponentId", query = "SELECT c FROM Components c WHERE c.componentId = :componentId"),
    @NamedQuery(name = "Components.findByName", query = "SELECT c FROM Components c WHERE c.name = :name"),
    @NamedQuery(name = "Components.findByPrice", query = "SELECT c FROM Components c WHERE c.price = :price"),
    @NamedQuery(name = "Components.findByStockQuantity", query = "SELECT c FROM Components c WHERE c.stockQuantity = :stockQuantity"),
    @NamedQuery(name = "Components.findByIsDeleted", query = "SELECT c FROM Components c WHERE c.isDeleted = :isDeleted"),
    @NamedQuery(name = "Components.findByDeletionDate", query = "SELECT c FROM Components c WHERE c.deletionDate = :deletionDate")})
public class Components implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "component_id")
    private Integer componentId;
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "price")
    private BigDecimal price;
    @Basic(optional = false)
    @Column(name = "stock_quantity")
    private int stockQuantity;
    @Column(name = "is_deleted")
    private Boolean isDeleted;
    @Column(name = "deletion_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date deletionDate;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "componentId")
    private Collection<MemoryModules> memoryModulesCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "componentId")
    private Collection<SaleItems> saleItemsCollection;
    @JoinColumn(name = "supplier_id", referencedColumnName = "supplier_id")
    @ManyToOne(optional = false)
    private Suppliers supplierId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "componentId")
    private Collection<GraphicsCards> graphicsCardsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "componentId")
    private Collection<Processors> processorsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "componentId")
    private Collection<WriteOffs> writeOffsCollection;

    public Components() {
    }

    public Components(Integer componentId) {
        this.componentId = componentId;
    }

    public Components(Integer componentId, String name, BigDecimal price, int stockQuantity) {
        this.componentId = componentId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public Integer getComponentId() {
        return componentId;
    }

    public void setComponentId(Integer componentId) {
        this.componentId = componentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public Date getDeletionDate() {
        return deletionDate;
    }

    public void setDeletionDate(Date deletionDate) {
        this.deletionDate = deletionDate;
    }

    public Collection<MemoryModules> getMemoryModulesCollection() {
        return memoryModulesCollection;
    }

    public void setMemoryModulesCollection(Collection<MemoryModules> memoryModulesCollection) {
        this.memoryModulesCollection = memoryModulesCollection;
    }

    public Collection<SaleItems> getSaleItemsCollection() {
        return saleItemsCollection;
    }

    public void setSaleItemsCollection(Collection<SaleItems> saleItemsCollection) {
        this.saleItemsCollection = saleItemsCollection;
    }

    public Suppliers getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Suppliers supplierId) {
        this.supplierId = supplierId;
    }

    public Collection<GraphicsCards> getGraphicsCardsCollection() {
        return graphicsCardsCollection;
    }

    public void setGraphicsCardsCollection(Collection<GraphicsCards> graphicsCardsCollection) {
        this.graphicsCardsCollection = graphicsCardsCollection;
    }

    public Collection<Processors> getProcessorsCollection() {
        return processorsCollection;
    }

    public void setProcessorsCollection(Collection<Processors> processorsCollection) {
        this.processorsCollection = processorsCollection;
    }

    public Collection<WriteOffs> getWriteOffsCollection() {
        return writeOffsCollection;
    }

    public void setWriteOffsCollection(Collection<WriteOffs> writeOffsCollection) {
        this.writeOffsCollection = writeOffsCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (componentId != null ? componentId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Components)) {
            return false;
        }
        Components other = (Components) object;
        if ((this.componentId == null && other.componentId != null) || (this.componentId != null && !this.componentId.equals(other.componentId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.Components[ componentId=" + componentId + " ]";
    }
    
}
