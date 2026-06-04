package az.fatia.filmmanagmentsystem.service.impl;


import az.fatia.filmmanagmentsystem.service.FlexibleRedisStore;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FlexibleRedisStoreImpl implements FlexibleRedisStore {

    private final RedisTemplate<String, Object> redisTemplate;
    private final JsonMapper redisJsonMapper;

    @Value("${app.redis.flexible.key-prefix:project}")
    private String keyPrefix;

    @Value("${app.redis.flexible.default-ttl:10m}")
    private Duration defaultTtl;

    private String compositeKey(String bucket, Object key) {
        return keyPrefix + ":" + bucket + ":" + key;
    }

    private String bucketPattern(String bucket) {
        return keyPrefix + ":" + bucket + ":*";
    }

    @Override
    public <T> void put(String bucket, Object key, T value) {
        put(bucket, key, value, defaultTtl);
    }

    @Override
    public <T> void put(String bucket, Object key, T value, Duration ttl) {
        if (ttl == null || ttl.isZero() || ttl.isNegative()) {
            putPersistent(bucket, key, value);
            return;
        }
        redisTemplate.opsForValue().set(compositeKey(bucket, key), value, ttl);
    }

    @Override
    public <T> void putPersistent(String bucket, Object key, T value) {
        redisTemplate.opsForValue().set(compositeKey(bucket, key), value);
    }

    @Override
    public <T> Optional<T> get(String bucket, Object key, Class<T> type) {
        Object raw = redisTemplate.opsForValue().get(compositeKey(bucket, key));
        if (raw == null) {
            return Optional.empty();
        }
        if (type.isInstance(raw)) {
            return Optional.of(type.cast(raw));
        }
        return Optional.of(redisJsonMapper.convertValue(raw, type));
    }

    @Override
    public boolean delete(String bucket, Object key) {
        Boolean removed = redisTemplate.delete(compositeKey(bucket, key));
        return Boolean.TRUE.equals(removed);
    }

    @Override
    public long deleteBucket(String bucket) {
        String pattern = bucketPattern(bucket);
        ScanOptions options = ScanOptions.scanOptions().match(pattern).count(256).build();
        List<String> keys = new ArrayList<>();
        try (Cursor<String> cursor = redisTemplate.scan(options)) {
            while (cursor.hasNext()) {
                keys.add(cursor.next());
            }
        }
        if (keys.isEmpty()) {
            return 0L;
        }
        Long deleted = redisTemplate.delete(keys);
        return deleted == null ? 0L : deleted;
    }

    @Override
    public boolean hasKey(String bucket, Object key) {
        Boolean exists = redisTemplate.hasKey(compositeKey(bucket, key));
        return Boolean.TRUE.equals(exists);
    }

}