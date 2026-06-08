package com.project.PmpManagement1.repo;

import com.project.PmpManagement1.model.logModel;
import com.project.PmpManagement1.model.userModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface logRepo extends JpaRepository<logModel, Integer> {
        @Modifying
        @Transactional
        @Query(value = "UPDATE user_log " +
                        "SET worked_time = :worked_time, end_time = :end_time " +
                        "WHERE username = :username " + // Match the log's username column
                        "AND date = :date", nativeQuery = true)
        void updateTotalTimeEndTime(
                        @Param("end_time") LocalTime end_time,
                        @Param("worked_time") LocalTime worked_time,
                        @Param("username") String username,
                        @Param("date") LocalDate date);

        Optional<logModel> findFirstByUserIdAndDate(userModel user, LocalDate date);

        List<logModel> findByUserId(userModel user);

        List<logModel> findByUserIdOrderByDateDesc(userModel sessionUser);

        @Modifying
        @Transactional
        @Query(value = "SELECT * FROM user_log l WHERE CAST(l.date AS date) = :today", nativeQuery = true)
        List<logModel> findAllByDate(@Param("today") LocalDate dateToday);
}
