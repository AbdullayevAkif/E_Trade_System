package com.example.e_trade_system.repository;


import com.example.e_trade_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    @Query("SELECT x from User x WHERE x.username = :usernameOrEmail OR x.email = :usernameOrEmail")
    Optional<User> findByUsernameOrEmail(@Param("usernameOrEmail") String usernameOrEmail);

    List<User> findByIsActiveTrue();

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    @Query("SELECT x from User x where " +
    "LOWER(x.firstName) like lower(concat('%', :searchTerm , '%')) OR " +
            "LOWER(x.lastName) like lower(concat('%', :searchTerm , '%')) OR " +
            "LOWER(x.username) like lower(concat('%', :searchTerm , '%'))")
    List<User> findBySearchTerm(@Param("searchTerm") String searchTerm);

//    @Query("SELECT x FROM User x WHERE " +
//            "LOWER(x.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
//            "LOWER(x.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
//            "LOWER(x.userName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")

    Optional<User> findByPhone(String phone);



}
