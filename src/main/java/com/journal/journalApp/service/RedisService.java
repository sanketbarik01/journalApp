package com.journal.journalApp.service;

import com.journal.journalApp.api_response.WeatherResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
public class RedisService {

    @Autowired
    private RedisTemplate redisTemplate;

    public <T> T get(String  key, Class<T> entityClass){
        try{
            Object o = redisTemplate.opsForValue().get(key);
            if (o == null) {
                return null;
            }
            String response = o.toString();

            // Remove null characters before the JSON starts
            response = response.replaceAll("^[\\x00-\\x20]+", "");

            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response,entityClass);
        }
        catch (Exception e){
            log.error("Exception ", e);
            return null;
        }

    }

    public void set(String  key, Object o,Long ttl){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonValue = objectMapper.writeValueAsString(o);
            redisTemplate.opsForValue().set(key,jsonValue,ttl);
        }
        catch (Exception e){
            log.error("Exception ", e);

        }

    }
}
