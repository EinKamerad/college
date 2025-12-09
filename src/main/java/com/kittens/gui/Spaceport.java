/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.kittens.gui;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


/**
 *
 * @author 10160@stud.pgt.su
 */
public class Spaceport {
    
    public EntityManager em;

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
    public void Session(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.kittens_spaceport_jar_1.0-SNAPSHOTPU");
        em = emf.createEntityManager();
    }
}
