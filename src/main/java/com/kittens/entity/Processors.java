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
@Table(name = "Processors")
@NamedQueries({
    @NamedQuery(name = "Processors.findAll", query = "SELECT p FROM Processors p"),
    @NamedQuery(name = "Processors.findByProcessorId", query = "SELECT p FROM Processors p WHERE p.processorId = :processorId"),
    @NamedQuery(name = "Processors.findByFrequency", query = "SELECT p FROM Processors p WHERE p.frequency = :frequency"),
    @NamedQuery(name = "Processors.findBySocket", query = "SELECT p FROM Processors p WHERE p.socket = :socket")})
public class Processors implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "processor_id")
    private Integer processorId;
    @Basic(optional = false)
    @Column(name = "frequency")
    private String frequency;
    @Basic(optional = false)
    @Column(name = "socket")
    private String socket;
    @JoinColumn(name = "component_id", referencedColumnName = "component_id")
    @ManyToOne(optional = false)
    private Components componentId;

    public Processors() {
    }

    public Processors(Integer processorId) {
        this.processorId = processorId;
    }

    public Processors(Integer processorId, String frequency, String socket) {
        this.processorId = processorId;
        this.frequency = frequency;
        this.socket = socket;
    }

    public Integer getProcessorId() {
        return processorId;
    }

    public void setProcessorId(Integer processorId) {
        this.processorId = processorId;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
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
        hash += (processorId != null ? processorId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Processors)) {
            return false;
        }
        Processors other = (Processors) object;
        if ((this.processorId == null && other.processorId != null) || (this.processorId != null && !this.processorId.equals(other.processorId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.Processors[ processorId=" + processorId + " ]";
    }
    
}
