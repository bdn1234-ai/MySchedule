package com.MySchedule.demo.repository;

import com.MySchedule.demo.entity.RefreshToken;
import com.MySchedule.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);

    // Tìm token của user cụ thể (hữu ích nếu muốn giới hạn 1 token/user, nếu một user có nhiều token thì lại khác)
    Optional<RefreshToken> findByUser(User user);

    @Modifying // lệnh thay đổi dữ liệu
    int deleteByUser(User user); // Xóa token theo user (dùng khi user logout khỏi tất cả thiết bị)

    // Xóa token cụ thể
    @Modifying
    void deleteByToken(String token);

    // Tìm tất cả refresh token của một user dựa vào userId
    @Query("SELECT r FROM RefreshToken r WHERE r.user.id = :userId")
    List<RefreshToken> findByUserId(@Param("userId") Integer userId);

    // Xóa tất cả refresh token của một user dựa vào userId
    @Modifying
    @Query("DELETE FROM RefreshToken r WHERE r.user.id = :userId")
    void deleteByUserId(@Param("userId") Long userId);
}
