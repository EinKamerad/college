package com.kittens.gui;

import com.kittens.entity.Directors;
import com.kittens.entity.Sellers;
import com.kittens.entity.Users;
import com.kittens.entity.WarehouseWorkers;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;

public class UserConnector {

    private EntityManager em;

    public UserConnector(EntityManager em) {
        this.em = em;
    }

    public UserRole getUserRole(Integer userId) {
        // Проверяем Directors
        try {
            Directors director = em.createNamedQuery("Directors.findByUserId", Directors.class)
                                   .setParameter("userId", userId)
                                   .getSingleResult();
            return UserRole.DIRECTOR;
        } catch (NoResultException e) {
            // Не директор — идём дальше
        }

        // Проверяем Sellers
        try {
            Sellers seller = em.createNamedQuery("Sellers.findByUserId", Sellers.class)
                               .setParameter("userId", userId)
                               .getSingleResult();
            return UserRole.SELLER;
        } catch (NoResultException e) {
            // Не продавец
        }

        // Проверяем WarehouseWorkers
        try {
            WarehouseWorkers worker = em.createNamedQuery("WarehouseWorkers.findByUserId", WarehouseWorkers.class)
                                        .setParameter("userId", userId)
                                        .getSingleResult();
            return UserRole.WAREHOUSE_WORKER;
        } catch (NoResultException e) {
            // Не кладовщик
        }
        return UserRole.UNKNOWN;
    }
    
        public enum UserRole {
        DIRECTOR,
        SELLER,
        WAREHOUSE_WORKER,
        UNKNOWN
    }
    // В UserConnector.java
    public void deleteUser(Integer userId) {
        UserRole role = getUserRole(userId);
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        // Удаляем из подкласса
        switch (role) {
            case DIRECTOR -> em.createQuery("DELETE FROM Director d WHERE d.userId = :id")
                               .setParameter("id", userId).executeUpdate();
            case SELLER -> em.createQuery("DELETE FROM Seller s WHERE s.userId = :id")
                             .setParameter("id", userId).executeUpdate();
            case WAREHOUSE_WORKER -> em.createQuery("DELETE FROM WarehouseWorker w WHERE w.userId = :id")
                                       .setParameter("id", userId).executeUpdate();
        }

        // Удаляем из Users
        Users user = em.find(Users.class, userId);
        if (user != null) {
            em.remove(user);
        }

        tx.commit();
    }
    
}