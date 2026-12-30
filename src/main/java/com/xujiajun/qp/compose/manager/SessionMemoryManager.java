package com.xujiajun.qp.compose.manager;

import com.xujiajun.qp.model.constant.RedisKey;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class SessionMemoryManager {

    private final StringRedisTemplate redisTemplate;

    public SessionMemoryManager(StringRedisTemplate stringRedisTemplate) {
        this.redisTemplate = stringRedisTemplate;
    }

    private static final Integer HISTORY_SIZE = 6;
    private static final Duration HISTORY_EXPIRE = Duration.ofMinutes(30);

    public List<String> getHistory(String sessionId) {
        String key = getKey(sessionId);
        return Optional
                .ofNullable(redisTemplate.opsForList().range(key, 0, -1))
                .orElseGet(List::of);
    }

    public void appendTurn(String sessionId, String userQuery, String assistantSummary) {
        String key = getKey(sessionId);
        redisTemplate.opsForList().rightPushAll(key, userQuery(userQuery), assistantSummary(assistantSummary));
        redisTemplate.opsForList().trim(key, -HISTORY_SIZE, - 1);
        redisTemplate.expire(key, HISTORY_EXPIRE);
        log.info("追加历史记录到redis: key={}", key);
    }

    public void clear(String sessionId) {
        String key = getKey(sessionId);
        redisTemplate.delete(key);
    }

    private String getKey(String sessionId) {
        return RedisKey.SESSION_MEMORY.getKey() + sessionId;
    }

    private String userQuery(String userQuery) {
        return "User: " + userQuery;
    }

    private String assistantSummary(String assistantSummary) {
        return "Assistant: " + assistantSummary;
    }
}
