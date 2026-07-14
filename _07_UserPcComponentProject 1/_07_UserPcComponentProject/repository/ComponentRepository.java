package com.barisd._07_UserPcComponentProject.repository;

import com.barisd._07_UserPcComponentProject.dto.ComponentTypeUsageDto;
import com.barisd._07_UserPcComponentProject.entity.Component;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.utility.JpaUtility;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ComponentRepository extends RepositoryManager<Component, Long> {

    private final EntityManager em;

    public ComponentRepository() {
        super(Component.class);
        this.em = JpaUtility.getEntityManager();
    }

    // Bileşen tipine göre filtreleme
    public List<Component> filterByComponentType(EComponentType type) {
        return em.createQuery("SELECT c FROM Component c WHERE c.type = :type", Component.class)
                .setParameter("type", type)
                .getResultList();
    }

    // PcId'ye göre bileşenleri listeleme
    public List<Component> findByPcId(Long pcId) {
        return em.createQuery("SELECT c FROM Component c WHERE c.pcId = :pcId", Component.class)
                .setParameter("pcId", pcId)
                .getResultList();
    }

    // Bileşen adına göre arama
    public List<Component> searchByName(String name) {
        return em.createQuery("SELECT c FROM Component c WHERE LOWER(c.name) LIKE LOWER(:name)", Component.class)
                .setParameter("name", "%" + name + "%")
                .getResultList();
    }

    // En çok kullanılan bileşen tipini getirme
    public ComponentTypeUsageDto getMostUsedComponentType() {
        return em.createQuery("""
            SELECT new com.barisd._07_UserPcComponentProject.dto.ComponentTypeUsageDto(c.type, COUNT(c)) 
            FROM Component c 
            GROUP BY c.type 
            ORDER BY COUNT(c) DESC
            """, ComponentTypeUsageDto.class)
                .setMaxResults(1)
                .getSingleResult();
    }

    //Pc de kaç tane component var.
    public long countComponentsByPcId(long pcId) {
        return em.createQuery("SELECT COUNT(c) FROM Component c WHERE c.pcId = :pcId", Long.class)
                .setParameter("pcId", pcId)
                .getSingleResult();
    }
    // Bileşen tiplerine göre dağılımı getirme
    public List<ComponentTypeUsageDto> getComponentTypeDistribution() {
        return em.createQuery("""
                SELECT new com.barisd._07_UserPcComponentProject.dto.ComponentTypeUsageDto(c.type, COUNT(c))
                FROM Component c
                GROUP BY c.type
                ORDER BY COUNT(c) DESC
                """, ComponentTypeUsageDto.class)
                .getResultList();
    }
}
