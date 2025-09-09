package com.MySchedule.demo.repository;

import com.MySchedule.demo.entity.ClassEntity;
import com.MySchedule.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import com.MySchedule.demo.entity.Schedule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {

    @Query("SELECT s FROM Schedule s WHERE s.classEntity.id = :classId ORDER BY s.timeSlot.id ASC")
    List<Schedule> findByClassId(Integer classId);

    @Query("SELECT s FROM Schedule s WHERE s.user.id = :teacherId ORDER BY s.timeSlot.id ASC")
    List<Schedule> findByTeacherId(Integer teacherId);


    @Query("SELECT s FROM Schedule s WHERE s.user.id = :teacherId AND s.classEntity.id = :classId")
    Optional<Schedule> findByTeacherIdAndClassId(@Param("teacherId") Integer teacherId, @Param("classId") Integer classId);

    // Tìm tất cả giáo viên dạy một lớp cụ thể
    @Query("SELECT DISTINCT s.user FROM Schedule s " +
            "WHERE s.classEntity.id = :classId")
    List<User> findTeachersByClassId(@Param("classId") Integer classId);

    // Tìm tất cả lớp mà một giáo viên đang dạy
    @Query("SELECT DISTINCT s.classEntity FROM Schedule s WHERE s.user.id = :teacherId")
    List<ClassEntity> findClassesByTeacherId(@Param("teacherId") Integer teacherId);
}
