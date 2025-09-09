package com.MySchedule.demo.service.auth;


import com.MySchedule.demo.entity.RefreshToken;
import com.MySchedule.demo.entity.User;
import com.MySchedule.demo.repository.RefreshTokenRepository;
import com.MySchedule.demo.repository.UserRepository;
import com.MySchedule.demo.utils.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class RefreshTokenService {

    @Value("${app.jwt.refresh-token.expiration-ms}")
    private Long refreshTokenDurationMs;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RedisUtil redisUtil;

    private final String REDIS_PREFIX = "refreshToken::"; // Tiền tố cho key trong Redis

    // Tìm token (ưu tiên Cache)
    // In RefreshTokenService
    public Optional<RefreshToken> findByToken(String token) {
        String redisKey = REDIS_PREFIX + token;
        Object cachedUserIdObj = redisUtil.get(redisKey);
        Long cachedUserId = null;
        if (cachedUserIdObj instanceof Integer) {
            cachedUserId = ((Integer) cachedUserIdObj).longValue();
        } else if (cachedUserIdObj instanceof Long) {
            cachedUserId = (Long) cachedUserIdObj;
        }
        if (cachedUserId != null) {
            return refreshTokenRepository.findByToken(token);
        }
        Optional<RefreshToken> tokenOpt = refreshTokenRepository.findByToken(token);
        if (tokenOpt.isPresent()) {
            RefreshToken refreshToken = tokenOpt.get();
            long ttlMillis = refreshToken.getExpireAt() - Instant.now().toEpochMilli();
            if (ttlMillis > 0) {
                redisUtil.set(redisKey, refreshToken.getUser().getId(), ttlMillis / 1000); // RedisUtil expects seconds
            }
        }
        return tokenOpt;
    }

    // Tạo mới Refresh Token
    @Transactional
    public RefreshToken createRefreshToken(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setExpireAt(Instant.now().plusMillis(refreshTokenDurationMs).toEpochMilli());
        refreshToken.setToken(UUID.randomUUID().toString());

        // Lưu vào DB
        refreshToken = refreshTokenRepository.save(refreshToken);

        // Cache ONLY userId, not the entire entity
        String redisKey = REDIS_PREFIX + refreshToken.getToken();
        redisUtil.set(redisKey, userId, refreshTokenDurationMs / 1000); // RedisUtil expects seconds

        return refreshToken;
    }

    // Kiểm tra hạn sử dụng
    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpireAt() < Instant.now().toEpochMilli()) {
            // Token hết hạn -> Xóa khỏi DB và Cache
            String redisKey = REDIS_PREFIX + token.getToken();
            redisUtil.remove(redisKey);
            refreshTokenRepository.delete(token);
        }
        return token;
    }

    // Xóa token theo User ID (dùng cho logout toàn bộ)
    @Transactional
    public void deleteByUserId(Integer userId) {
        // Xóa khỏi DB
        List<RefreshToken> userTokens = refreshTokenRepository.findByUserId(userId);
        refreshTokenRepository.deleteByUserId(userId);

        // Xóa khỏi Redis cache
        for (RefreshToken token : userTokens) {
            String redisKey = REDIS_PREFIX + token.getToken();
            redisUtil.remove(redisKey);
        }
    }

    // Xóa token cụ thể (dùng cho logout từ một thiết bị)
    @Transactional
    public void deleteByToken(String token) {
        Optional<RefreshToken> tokenOpt = refreshTokenRepository.findByToken(token);
        if (tokenOpt.isPresent()) {
            // Xóa khỏi DB
            refreshTokenRepository.deleteById(tokenOpt.get().getId());

            // Xóa khỏi Redis cache
            String redisKey = REDIS_PREFIX + token;
            redisUtil.remove(redisKey);
        }
    }
}
