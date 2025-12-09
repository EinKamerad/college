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
@Table(name = "GraphicsCards")
@NamedQueries({
    @NamedQuery(name = "GraphicsCards.findAll", query = "SELECT g FROM GraphicsCards g"),
    @NamedQuery(name = "GraphicsCards.findByGraphicCardId", query = "SELECT g FROM GraphicsCards g WHERE g.graphicCardId = :graphicCardId"),
    @NamedQuery(name = "GraphicsCards.findByMemorySize", query = "SELECT g FROM GraphicsCards g WHERE g.memorySize = :memorySize")})
public class GraphicsCards implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "graphic_card_id")
    private Integer graphicCardId;
    @Basic(optional = false)
    @Column(name = "memory_size")
    private String memorySize;
    @JoinColumn(name = "component_id", referencedColumnName = "component_id")
    @ManyToOne(optional = false)
    private Components componentId;

    public GraphicsCards() {
    }

    public GraphicsCards(Integer graphicCardId) {
        this.graphicCardId = graphicCardId;
    }

    public GraphicsCards(Integer graphicCardId, String memorySize) {
        this.graphicCardId = graphicCardId;
        this.memorySize = memorySize;
    }

    public Integer getGraphicCardId() {
        return graphicCardId;
    }

    public void setGraphicCardId(Integer graphicCardId) {
        this.graphicCardId = graphicCardId;
    }

    public String getMemorySize() {
        return memorySize;
    }

    public void setMemorySize(String memorySize) {
        this.memorySize = memorySize;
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
        hash += (graphicCardId != null ? graphicCardId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GraphicsCards)) {
            return false;
        }
        GraphicsCards other = (GraphicsCards) object;
        if ((this.graphicCardId == null && other.graphicCardId != null) || (this.graphicCardId != null && !this.graphicCardId.equals(other.graphicCardId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.GraphicsCards[ graphicCardId=" + graphicCardId + " ]";
    }
    
}
