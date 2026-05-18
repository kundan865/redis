package com.redis.redis.repository;

import com.redis.redis.entity.User;
import com.redis.redis.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
@RequiredArgsConstructor
public class UserRepository {

    private final RedisTemplate redisTemplate;
    private static final String KEY="USERS";

    public User save(User user){
        redisTemplate.opsForHash().put(KEY,user.getId(),user);
        return user;
    }

    public User get(String userId){
        User user = (User) redisTemplate.opsForHash().get(KEY, userId);

        if (user == null) {
            throw new UserNotFoundException("User not found with id: "+userId);
        }

        return user;
    }

    public Map<Object,Object> findAll(){
        return redisTemplate.opsForHash().entries(KEY);
    }

    public String delete(String userId){
        User user = (User) redisTemplate.opsForHash().get(KEY, userId);

        if (user == null) {
            throw new UserNotFoundException("User not found with id: "+userId);
        }

        redisTemplate.opsForHash().delete(KEY,userId);

        return "user deleted successfully "+userId;
    }

    public User update(String id,User user){

        String userId = user.getId();
        User user1 = (User) redisTemplate.opsForHash().get(KEY,userId);

        if (user1 == null) {
            throw new UserNotFoundException("User not found with id: "+userId);
        }

        redisTemplate.opsForHash().delete(KEY,userId);
        redisTemplate.opsForHash().put(KEY,id,user);
        return user;
    }

}

