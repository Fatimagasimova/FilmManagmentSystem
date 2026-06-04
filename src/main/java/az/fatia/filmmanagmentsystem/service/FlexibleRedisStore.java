package az.fatia.filmmanagmentsystem.service;

import java.time.Duration;
import java.util.Optional;

public interface FlexibleRedisStore {

    <T> void put(String bucket, Object key, T value);

    <T> void put(String bucket, Object key, T value, Duration ttl);

    <T> void putPersistent(String bucket, Object key, T value);

    <T> Optional<T> get(String bucket, Object key, Class<T> type);

    boolean delete(String bucket, Object key);

    long deleteBucket(String bucket);

    boolean hasKey(String bucket, Object key);
}