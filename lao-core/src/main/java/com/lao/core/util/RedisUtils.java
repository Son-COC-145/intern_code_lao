package com.lao.core.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class RedisUtils {

    private static final Logger log = LoggerFactory.getLogger(RedisUtils.class);
    private final RedisTemplate<String, Object> redisTemplate;

    @Autowired
    public RedisUtils(@Autowired(required = false) RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * Lưu trữ dữ liệu vào Redis không có TTL.
     *
     * @param key   Key để lưu trữ dữ liệu.
     * @param value Giá trị cần lưu trữ.
     */
    public void save(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * Lưu trữ dữ liệu vào Redis với TTL.
     *
     * @param key     Key để lưu trữ dữ liệu.
     * @param value   Giá trị cần lưu trữ.
     * @param timeout Thời gian sống của key.
     * @param unit    Đơn vị thời gian của TTL.
     */
    public void saveWithTTL(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    /**
     * Thiết lập TTL cho key đã tồn tại.
     *
     * @param key     Key cần thiết lập TTL.
     * @param timeout Thời gian sống của key.
     * @param unit    Đơn vị thời gian của TTL.
     */
    public void setTTLForKey(String key, long timeout, TimeUnit unit) {
        redisTemplate.expire(key, timeout, unit);
    }

    /**
     * Lấy dữ liệu từ Redis.
     *
     * @param key Key để lấy dữ liệu.
     * @return Giá trị tương ứng với key, hoặc null nếu key không tồn tại.
     */
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    /**
     * Xóa dữ liệu từ Redis.
     *
     * @param key Key cần xóa.
     */
    public void delete(String key) {
        redisTemplate.delete(key);
    }

    /**
     * Kiểm tra key có tồn tại trong Redis hay không.
     *
     * @param key Key cần kiểm tra.
     * @return true nếu key tồn tại, ngược lại là false.
     */
    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    /**
     * Lấy TTL của một key.
     *
     * @param key Key cần lấy TTL.
     * @param unit Đơn vị thời gian của TTL.
     * @return TTL của key, hoặc -1 nếu key không tồn tại hoặc không có TTL.
     */
    public long getTTL(String key, TimeUnit unit) {
        Long ttl = redisTemplate.getExpire(key, unit);
        return (ttl != null) ? ttl : -1;
    }

    public void updateWithoutChangingTTL(String key, Object newValue) {
        if (Boolean.TRUE.equals(redisTemplate.hasKey(key))) {
            // Retrieve the current TTL
            Long ttl = redisTemplate.getExpire(key, TimeUnit.SECONDS);

            // Update the value
            redisTemplate.opsForValue().set(key, newValue);

            // Reapply the TTL if it exists and is greater than 0
            if (ttl != null && ttl > 0) {
                redisTemplate.expire(key, ttl, TimeUnit.SECONDS);
            }
        } else {
            log.info("Key does not exist: " + key);
        }
    }
}
