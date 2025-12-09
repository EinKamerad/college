/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.entity;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author 10160@stud.pgt.su
 */
@Entity
@Table(name = "WriteOffs")
@NamedQueries({
    @NamedQuery(name = "WriteOffs.findAll", query = "SELECT w FROM WriteOffs w"),
    @NamedQuery(name = "WriteOffs.findByWriteoffId", query = "SELECT w FROM WriteOffs w WHERE w.writeoffId = :writeoffId"),
    @NamedQuery(name = "WriteOffs.findByQuantity", query = "SELECT w FROM WriteOffs w WHERE w.quantity = :quantity"),
    @NamedQuery(name = "WriteOffs.findByWriteoffDate", query = "SELECT w FROM WriteOffs w WHERE w.writeoffDate = :writeoffDate"),
    @NamedQuery(name = "WriteOffs.findByIsDefect", query = "SELECT w FROM WriteOffs w WHERE w.isDefect = :isDefect")})
public class WriteOffs implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "writeoff_id")
    private Integer writeoffId;
    @Basic(optional = false)
    @Column(name = "quantity")
    private int quantity;
    @Basic(optional = false)
    @Lob
    @Column(name = "reason")
    private String reason;
    @Basic(optional = false)
    @Column(name = "writeoff_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date writeoffDate;
    @Basic(optional = false)
    @Column(name = "is_defect")
    private Boolean isDefect;
    @JoinColumn(name = "component_id", referencedColumnName = "component_id")
    @ManyToOne(optional = false)
    private Components componentId;
    @JoinColumn(name = "seller_id", referencedColumnName = "seller_id")
    @ManyToOne(optional = false)
    private Sellers sellerId;

    public WriteOffs() {
    }

    public WriteOffs(Integer writeoffId) {
        this.writeoffId = writeoffId;
    }

    public WriteOffs(Integer writeoffId, int quantity, String reason, Date writeoffDate, Boolean isDefect) {
        this.writeoffId = writeoffId;
        this.quantity = quantity;
        this.reason = reason;
        this.writeoffDate = writeoffDate;
        this.isDefect = isDefect;
    }

    public Integer getWriteoffId() {
        return writeoffId;
    }

    public void setWriteoffId(Integer writeoffId) {
        this.writeoffId = writeoffId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Date getWriteoffDate() {
        return writeoffDate;
    }

    public void setWriteoffDate(Date writeoffDate) {
        this.writeoffDate = writeoffDate;
    }

    public Boolean getIsDefect() {
        return isDefect;
    }

    public void setIsDefect(Boolean isDefect) {
        this.isDefect = isDefect;
    }

    public Components getComponentId() {
        return componentId;
    }

    public void setComponentId(Components componentId) {
        this.componentId = componentId;
    }

    public Sellers getSellerId() {
        return sellerId;
    }

    public void setSellerId(Sellers sellerId) {
        this.sellerId = sellerId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (writeoffId != null ? writeoffId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof WriteOffs)) {
            return false;
        }
        WriteOffs other = (WriteOffs) object;
        if ((this.writeoffId == null && other.writeoffId != null) || (this.writeoffId != null && !this.writeoffId.equals(other.writeoffId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.WriteOffs[ writeoffId=" + writeoffId + " ]";
    }
    
}
