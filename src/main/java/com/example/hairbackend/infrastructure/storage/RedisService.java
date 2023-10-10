package com.example.hairbackend.infrastructure.storage;

import com.sun.jdi.request.DuplicateRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Service
public class RedisService {

    private final RedisTemplate<String, String> redisTemplate;

    public Boolean addWithDeduplication(String requestKey, String value, int timeout){
        if (redisTemplate.hasKey(requestKey)){
            return false;
        }
        redisTemplate.opsForValue().set(requestKey, value, timeout, TimeUnit.SECONDS);
        return true;
    }
}
