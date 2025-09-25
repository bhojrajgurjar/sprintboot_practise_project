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


    @GetMapping("/id/{id}")
    public ResponseEntity<User> getById(@PathVariable ObjectId id){
        return userService.findById(id);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<?> delete(){

        return userService.delete();

    }

    @PutMapping("update/id/{id}")
    public ResponseEntity<User> updateById(@PathVariable ObjectId id,@RequestBody User user){
        return userService.updateById(id,user);
    }

    @PutMapping("/update")
    public ResponseEntity<User> updateByUsername(@RequestBody User user){
        return userService.updateByUsername(user);
    }
}
