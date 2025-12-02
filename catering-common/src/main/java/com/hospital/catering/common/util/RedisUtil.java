package com.hospital.catering.common.util;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * Redis操作工具类
 */
@Component
public class RedisUtil {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 存储数据到Redis（带过期时间）
     * @param key 键
     * @param value 值
     * @param timeout 过期时间
     * @param unit 时间单位
     * @return 是否存储成功
     */
    public boolean setEx(String key, Object value, long timeout, TimeUnit unit) {
        try {
            redisTemplate.opsForValue().set(key, value, timeout, unit);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 根据key获取数据
     * @param key 键
     * @return 存储的值
     */
    public Object get(String key) {
        return key == null ? null : redisTemplate.opsForValue().get(key);
    }

    /**
     * 删除Redis中的key
     * @param key 键
     * @return 是否删除成功
     */
    public boolean delete(String key) {
        return key != null && redisTemplate.delete(key);
    }

    /**
     * 刷新key的过期时间
     * @param key 键
     * @param timeout 新的过期时间
     * @param unit 时间单位
     * @return 是否刷新成功
     */
    public boolean expire(String key, long timeout, TimeUnit unit) {
        try {
            if (hasKey(key)) {
                redisTemplate.expire(key, timeout, unit);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 判断key是否存在
     * @param key 键
     * @return 是否存在
     */
    public boolean hasKey(String key) {
        try {
            return redisTemplate.hasKey(key);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}