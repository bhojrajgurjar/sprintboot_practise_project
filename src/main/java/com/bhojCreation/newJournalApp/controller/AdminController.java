package com.bhojCreation.newJournalApp.controller;

import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    @GetMapping("/getAll")
    public ResponseEntity<?> getAll(){
        return userService.getAll();
    }

    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin(@RequestBody User user){
        return userService.saveAdmin(user);
    }
}
