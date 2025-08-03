package com.example.User;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequestMapping("/user")
@RestController
public class UserController {
    @Autowired
    private UserRepo userRepo;

    @PostMapping
    public void addnewuser(@RequestBody User user) {
        userRepo.addnewuser(user);

    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
         return userRepo.getuserByid(id);
    }

    @GetMapping("/{username}")
    public User getUserByUsername(@PathVariable String name){

        return userRepo.getUserByUsername(name);
    }
    @PutMapping
    public void updateUser(@RequestBody User user){

        userRepo.updateUser(user);
    }
    @DeleteMapping("/{id}")
    public void deleteuser(@PathVariable int id){
        userRepo.deleteuser(id);

    }
    @GetMapping
    public List<User> getallusers(){
        return userRepo.getallusers( );
    }
    @PostMapping("/{login}")
    public User login (@RequestBody Map<String ,String > login){
        return userRepo.logginuser(login.get("username"),login.get("password"));
    }
}