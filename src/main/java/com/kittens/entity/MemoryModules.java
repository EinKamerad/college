/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.entity;

import java.io.Serializable;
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
@Table(name = "MemoryModules")
@NamedQueries({
    @NamedQuery(name = "MemoryModules.findAll", query = "SELECT m FROM MemoryModules m"),
    @NamedQuery(name = "MemoryModules.findByMemoryModuleId", query = "SELECT m FROM MemoryModules m WHERE m.memoryModuleId = :memoryModuleId"),
    @NamedQuery(name = "MemoryModules.findByCapacity", query = "SELECT m FROM MemoryModules m WHERE m.capacity = :capacity"),
    @NamedQuery(name = "MemoryModules.findByMemoryType", query = "SELECT m FROM MemoryModules m WHERE m.memoryType = :memoryType")})
public class MemoryModules implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "memory_module_id")
    private Integer memoryModuleId;
    @Basic(optional = false)
    @Column(name = "capacity")
    private String capacity;
    @Basic(optional = false)
    @Column(name = "memory_type")
    private String memoryType;
    @JoinColumn(name = "component_id", referencedColumnName = "component_id")
    @ManyToOne(optional = false)
    private Components componentId;

    public MemoryModules() {
    }

    public MemoryModules(Integer memoryModuleId) {
        this.memoryModuleId = memoryModuleId;
    }

    public MemoryModules(Integer memoryModuleId, String capacity, String memoryType) {
        this.memoryModuleId = memoryModuleId;
        this.capacity = capacity;
        this.memoryType = memoryType;
    }

    public Integer getMemoryModuleId() {
        return memoryModuleId;
    }

    public void setMemoryModuleId(Integer memoryModuleId) {
        this.memoryModuleId = memoryModuleId;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getMemoryType() {
        return memoryType;
    }

    public void setMemoryType(String memoryType) {
        this.memoryType = memoryType;
    }

    public Components getComponentId() {
        return componentId;
    }

    public void setComponentId(Components componentId) {
        this.componentId = componentId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (memoryModuleId != null ? memoryModuleId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MemoryModules)) {
            return false;
        }
        MemoryModules other = (MemoryModules) object;
        if ((this.memoryModuleId == null && other.memoryModuleId != null) || (this.memoryModuleId != null && !this.memoryModuleId.equals(other.memoryModuleId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.MemoryModules[ memoryModuleId=" + memoryModuleId + " ]";
    }
    
}
