package com.bhojCreation.newJournalApp.controller;

import com.bhojCreation.newJournalApp.Utils.JwtUtils;
import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.service.UserDetailServiceImp;
import com.bhojCreation.newJournalApp.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@Slf4j
public class PublicController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailServiceImp userDetailServiceImp;
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private UserService userService;
    @PostMapping("/sign-up")
    public ResponseEntity<User> createEntry(@RequestBody User user){
        return userService.saveUser(user);
    }
    @PostMapping("/log-in")
    public ResponseEntity<?> logIn(@RequestBody User user){
         try {
             authenticationManager.authenticate(
                     new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
             UserDetails userDetails = userDetailServiceImp.loadUserByUsername(user.getUsername());
             String jwt = jwtUtils.generateToken(userDetails.getUsername());

             return new ResponseEntity<>(jwt, HttpStatus.OK);

         }catch (Exception e){
             log.error("Exception occured while createAuthentication",e);
             return new ResponseEntity<>("Incorrect Username or Password",HttpStatus.NOT_FOUND);
         }

    }

    @GetMapping("/health-check")
    public String HealthCheckController(){
        return "OK";
    }
}
