/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.entity;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Root;

/**
 *
 * @author 10160@stud.pgt.su
 */
@Entity
@Table(name = "WarehouseWorkers")
@NamedQueries({
    @NamedQuery(name = "WarehouseWorkers.findAll", query = "SELECT w FROM WarehouseWorkers w"),
    @NamedQuery(name = "WarehouseWorkers.findByWarehouseWorkerId", query = "SELECT w FROM WarehouseWorkers w WHERE w.warehouseWorkerId = :warehouseWorkerId"),
    @NamedQuery(name = "WarehouseWorkers.findByUserId", query = "SELECT w FROM WarehouseWorkers w WHERE w.userId.userId = :userId")})
public class WarehouseWorkers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "warehouse_worker_id")
    private Integer warehouseWorkerId;
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    @ManyToOne(optional = false)
    private Users userId;

    public WarehouseWorkers() {
    }

    public WarehouseWorkers(Integer warehouseWorkerId) {
        this.warehouseWorkerId = warehouseWorkerId;
    }

    public Integer getWarehouseWorkerId() {
        return warehouseWorkerId;
    }

    public void setWarehouseWorkerId(Integer warehouseWorkerId) {
        this.warehouseWorkerId = warehouseWorkerId;
    }

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (warehouseWorkerId != null ? warehouseWorkerId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof WarehouseWorkers)) {
            return false;
        }
        WarehouseWorkers other = (WarehouseWorkers) object;
        return !((this.warehouseWorkerId == null && other.warehouseWorkerId != null) || (this.warehouseWorkerId != null && !this.warehouseWorkerId.equals(other.warehouseWorkerId)));
    }

    @Override
    public String toString() {
        return "com.kittens.entity.WarehouseWorkers[ warehouseWorkerId=" + warehouseWorkerId + " ]";
    }
    
    public List<WarehouseWorkers> getUserWarehouseWorkers(int sellerId,EntityManager em){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<WarehouseWorkers> cq = cb.createQuery(WarehouseWorkers.class);
        Root <WarehouseWorkers> root = cq.from(WarehouseWorkers.class);
        Join<WarehouseWorkers,Users> user=root.join(WarehouseWorkers_.userId);
        user.on(cb.equal(user.get(Users_.userId), sellerId));
        cq.select(root).where(cb.equal(user.get(Users_.userId),sellerId));
        TypedQuery query = em.createQuery(cq);
        List<WarehouseWorkers> userWarehouseWorkers = query.getResultList();
        return userWarehouseWorkers;
    }
    
}
