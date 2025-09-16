package com.bhojCreation.newJournalApp.controller;

import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/create")
    public ResponseEntity<User> createEntry(@RequestBody User user){
        return userService.saveUser(user);
    }
    @GetMapping("/getAll")
    public ResponseEntity<?> getAll(){
        return userService.getAll();
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<User> getById(@PathVariable ObjectId id){
        return userService.findById(id);
    }
    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<?> deleteById(@PathVariable ObjectId id){

        return userService.deleteById(id);

    }

    @PutMapping("update/id/{id}")
    public ResponseEntity<User> updateById(@PathVariable ObjectId id,@RequestBody User user){
        return userService.updateById(id,user);
    }

    @PutMapping("update/username")
    public ResponseEntity<User> updateByUsername(@RequestBody User user){
        return userService.updateByUsername(user);
    }
}
