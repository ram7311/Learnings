package com.redis.redispractice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.redis.redispractice.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {

    @Autowired
    private RedisTemplate redisTemplate;

    public Object get(Long id) throws Exception {

        Object obj = redisTemplate.opsForValue().get(id.toString());
        if(obj != null){
            return obj;
        }
        return null;
    }

    public void set(Long id, Object obj, Long timeLimit) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        String s = mapper.writeValueAsString(obj);

        redisTemplate.opsForValue().set(id.toString(),s, timeLimit);
    }
}
