package com.barisd._07_UserPcComponentProject.repository;

import com.barisd._07_UserPcComponentProject.entity.Pc;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.utility.JpaUtility;
import jakarta.persistence.EntityManager;

import java.util.List;

public class PcRepository extends RepositoryManager<Pc, Long> {

    private final EntityManager em;

    public PcRepository() {
        super(Pc.class);
        this.em = JpaUtility.getEntityManager();
    }

    // UserId'ye göre bilgisayarları listeleme
    public List<Pc> findByUserId(Long userId) {
        return em.createQuery("SELECT p FROM Pc p WHERE p.userId = :userId", Pc.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    // Bilgisayar adına göre arama
    public List<Pc> searchByPcName(String pcName) {
        return em.createQuery("SELECT p FROM Pc p WHERE LOWER(p.pcName) LIKE LOWER(:pcName)", Pc.class)
                .setParameter("pcName", "%" + pcName + "%")
                .getResultList();
    }

    // Belirli bir bileşen tipine sahip bilgisayarları listeleme
    public List<Pc> findByComponentType(EComponentType componentType) {
        return em.createQuery("""
            SELECT DISTINCT p 
            FROM Pc p 
            JOIN Component c ON p.id = c.pcId 
            WHERE c.type = :type
            """, Pc.class)
                .setParameter("type", componentType)
                .getResultList();
    }

    // Kullanıcıya ait bilgisayar sayısını hesaplama
    public Long countByUserId(Long userId) {
        return em.createQuery("SELECT COUNT(p) FROM Pc p WHERE p.userId = :userId", Long.class)
                .setParameter("userId", userId)
                .getSingleResult();
    }
}
