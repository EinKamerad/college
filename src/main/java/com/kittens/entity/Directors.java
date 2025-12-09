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
@Table(name = "Directors")
@NamedQueries({
    @NamedQuery(name = "Directors.findAll", query = "SELECT d FROM Directors d"),
    @NamedQuery(name = "Directors.findByDirectorId", query = "SELECT d FROM Directors d WHERE d.directorId = :directorId"),
    @NamedQuery(name = "Directors.findByUserId", query = "SELECT d FROM Directors d WHERE d.userId.userId = :userId")})
public class Directors implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "director_id")
    private Integer directorId;
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    @ManyToOne(optional = false)
    private Users userId;

    public Directors() {
    }

    public Directors(Integer directorId) {
        this.directorId = directorId;
    }

    public Integer getDirectorId() {
        return directorId;
    }

    public void setDirectorId(Integer directorId) {
        this.directorId = directorId;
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
        hash += (directorId != null ? directorId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Directors)) {
            return false;
        }
        Directors other = (Directors) object;
        if ((this.directorId == null && other.directorId != null) || (this.directorId != null && !this.directorId.equals(other.directorId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.Directors[ directorId=" + directorId + " ]";
    }
    
    public List<Directors> getUserDirectors(int directorId,EntityManager em){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Directors> cq = cb.createQuery(Directors.class);
        Root <Directors> root = cq.from(Directors.class);
        Join<Directors,Users> user=root.join(Directors_.userId);
        user.on(cb.equal(user.get(Users_.userId), directorId));
        cq.select(root).where(cb.equal(user.get(Users_.userId),directorId));
        TypedQuery query = em.createQuery(cq);
        List<Directors> userDirectors = query.getResultList();
        return userDirectors;
    }
    
}
