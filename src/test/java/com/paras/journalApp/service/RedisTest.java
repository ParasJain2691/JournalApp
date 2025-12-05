package com.paras.journalApp.service;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
public class RedisTest {

    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    void redisCheck(){
        redisTemplate.opsForValue().set("email", "theparasjain2691@gmail.com");
        Object email = redisTemplate.opsForValue().get("salary");
        System.out.println(email);
    }
}
