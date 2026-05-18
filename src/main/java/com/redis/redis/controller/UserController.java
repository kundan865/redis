package com.redis.redis.controller;

import com.redis.redis.entity.User;
import com.redis.redis.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/redis")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @PostMapping("/create-user")
    public User save(@RequestBody User user){
        User savesUser=userRepository.save(user);
        return savesUser;
    }

    @PutMapping("/update-user/{userId}")
    public User update(@PathVariable String userId, @RequestBody User user){

        User updateUser = userRepository.update(userId,user);

        return updateUser;
    }

    @GetMapping("/get-user/{userId}")
    public User get(@PathVariable String userId){
        User user=userRepository.get(userId);
        return user;
    }

    @GetMapping("/get-all-user")
    public List<User> getAll(){
        Map<Object,Object> map=userRepository.findAll();
        List<User> users = map.values()
                .stream()
                .map(obj -> (User) obj)
                .toList();

        return users;
    }

    @DeleteMapping("/delete-user/{userId}")
    public void delete(@PathVariable String userId){
        userRepository.delete(userId);
    }
}
