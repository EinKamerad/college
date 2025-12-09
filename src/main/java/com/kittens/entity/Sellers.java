/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kittens.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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
import javax.persistence.OneToMany;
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
@Table(name = "Sellers")
@NamedQueries({
    @NamedQuery(name = "Sellers.findAll", query = "SELECT s FROM Sellers s"),
    @NamedQuery(name = "Sellers.findBySellerId", query = "SELECT s FROM Sellers s WHERE s.sellerId = :sellerId"),
    @NamedQuery(name = "Sellers.findByUserId", query = "SELECT s FROM Sellers s WHERE s.userId.userId = :userId")})
public class Sellers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "seller_id")
    private Integer sellerId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sellerId")
    private Collection<Sales> salesCollection;
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    @ManyToOne(optional = false)
    private Users userId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sellerId")
    private Collection<WriteOffs> writeOffsCollection;

    public Sellers() {
    }

    public Sellers(Integer sellerId) {
        this.sellerId = sellerId;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public void setSellerId(Integer sellerId) {
        this.sellerId = sellerId;
    }

    public Collection<Sales> getSalesCollection() {
        return salesCollection;
    }

    public void setSalesCollection(Collection<Sales> salesCollection) {
        this.salesCollection = salesCollection;
    }

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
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
        hash += (sellerId != null ? sellerId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Sellers)) {
            return false;
        }
        Sellers other = (Sellers) object;
        if ((this.sellerId == null && other.sellerId != null) || (this.sellerId != null && !this.sellerId.equals(other.sellerId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.kittens.entity.Sellers[ sellerId=" + sellerId + " ]";
    }

    public List<Sellers> getUserSellers(int sellerId,EntityManager em){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Sellers> cq = cb.createQuery(Sellers.class);
        Root <Sellers> root = cq.from(Sellers.class);
        Join<Sellers,Users> user=root.join(Sellers_.userId);
        user.on(cb.equal(user.get(Users_.userId), sellerId));
        cq.select(root).where(cb.equal(user.get(Users_.userId),sellerId));
        TypedQuery query = em.createQuery(cq);
        List<Sellers> userSellers = query.getResultList();
        return userSellers;
    }
    
}
