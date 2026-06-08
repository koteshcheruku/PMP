package com.project.PmpManagement1.repo;

import com.project.PmpManagement1.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.project.PmpManagement1.model.userModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface userRepo extends JpaRepository<userModel, Integer> {
    userModel findByUsername(String username);

    @Transactional
    @Query("SELECT u.password FROM userModel u WHERE u.username = :username")
    String findPasswordByUsername(@Param("username") String username);

    @Transactional
    @Query("SELECT u.Id FROM userModel u WHERE u.username = :username")
    Optional<String> findIdByUsername(@Param("username") String username);

    boolean existsByUsername(String username);

    @Transactional
    long countByRole(@Param("role") Role role);

    @Transactional
    @Query(value = "SELECT u.username FROM user_info u", nativeQuery = true)
    List<String> findAllUsernames();

    // @Query("ALTER TABLE userModel u"+
    // "ADD COLUMN :date varchar(30)")

    @Modifying
    @Transactional
    @Query(value = "UPDATE user_info " +
            "SET in_out = :in_out " +
            "WHERE username = :username ", // Match the log's username column
            nativeQuery = true)
    void UpdateStatus(
            @Param("in_out") String in_out,
            @Param("username") String username);
}
