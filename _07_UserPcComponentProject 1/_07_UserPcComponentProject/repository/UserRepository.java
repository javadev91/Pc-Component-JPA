package com.barisd._07_UserPcComponentProject.repository;

import com.barisd._07_UserPcComponentProject.dto.UserPcCountDto;
import com.barisd._07_UserPcComponentProject.entity.User;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.utility.JpaUtility;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class UserRepository extends RepositoryManager<User, Long> {

    private final EntityManager em;

    public UserRepository() {
        super(User.class);
        this.em = JpaUtility.getEntityManager();
    }
    // Find user by ID
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(em.find(User.class, id));
    }

    // İsme göre kullanıcı arama
    public List<User> findByName(String name) {
        return em.createQuery("SELECT u FROM User u WHERE LOWER(u.name) LIKE LOWER(:name)", User.class)
                .setParameter("name", "%" + name + "%")
                .getResultList();
    }

    // Adrese göre kullanıcı filtreleme
    public List<User> filterByAddress(String address) {
        return em.createQuery("SELECT u FROM User u WHERE LOWER(u.address) LIKE LOWER(:address)", User.class)
                .setParameter("address", "%" + address + "%")
                .getResultList();
    }

    // Yaş aralığına göre kullanıcı filtreleme
    public List<User> filterByAgeRange(int minAge, int maxAge) {
        return em.createQuery("SELECT u FROM User u WHERE u.age BETWEEN :minAge AND :maxAge", User.class)
                .setParameter("minAge", minAge)
                .setParameter("maxAge", maxAge)
                .getResultList();
    }

    // Belirli bir bileşene sahip kullanıcıları filtreleme
    public List<User> findUsersByComponentType(EComponentType componentType) {
        return em.createQuery("""
                SELECT DISTINCT u 
                FROM User u 
                JOIN Pc p ON u.id = p.userId 
                JOIN Component c ON p.id = c.pcId 
                WHERE c.type = :type
                """, User.class)
                .setParameter("type", componentType)
                .getResultList();
    }

    // Bilgisayar sayısına göre kullanıcıları sıralı listeleme (çoktan aza)
    public List<UserPcCountDto> findAllUsersOrderByPcCountDesc() {
        return em.createQuery("""
            SELECT new com.barisd._07_UserPcComponentProject.dto.UserPcCountDto(u.id, u.name, COUNT(p))
            FROM User u
            LEFT JOIN Pc p ON u.id = p.userId
            GROUP BY u.id, u.name
            ORDER BY COUNT(p) DESC
            """, UserPcCountDto.class)
                .getResultList();
    }

}