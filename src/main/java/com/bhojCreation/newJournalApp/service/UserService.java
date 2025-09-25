package com.bhojCreation.newJournalApp.service;

import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.respository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ResponseEntity<User> saveUser(User user){
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userRepository.save(user);
            log.error("error");
            log.info("info");
            log.trace("trace");
            log.warn("warn");
            log.debug("debug");
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
    public ResponseEntity<?> saveAdmin(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER","ADMIN"));
            userRepository.save(user);
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getAll(){

        List<User> all = userRepository.findAll();
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<User> findById(ObjectId id) {

        try{
            Optional<User> user = userRepository.findById(id);
            if(user.isPresent()){
                return new ResponseEntity<>(user.get(),HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
    }

    public ResponseEntity<?> delete() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();

            userRepository.deleteByUsername(username);

            return new ResponseEntity<>(HttpStatus.NO_CONTENT);

        }catch (Exception e)  {
            e.printStackTrace();
            return new ResponseEntity<>("Unsuccessful",HttpStatus.NOT_MODIFIED);
        }
    }
    public ResponseEntity<User> updateById(ObjectId id, User newUser) {
        User user = userRepository.findById(id).orElseThrow();
        if(user!=null){
            user.setUsername(newUser.getUsername()!=null && newUser.getUsername()!=""? newUser.getUsername() : user.getUsername());
            user.setPassword(newUser.getPassword()!=null && newUser.getPassword()!=""? newUser.getPassword() : user.getPassword());

            userRepository.save(user);
            return new ResponseEntity<>(user,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<User> updateByUsername(User user) {
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User userInDb = userRepository.findByUsername(username);

            userInDb.setPassword(user.getPassword());
            userInDb.setUsername(user.getUsername());
            saveUser(userInDb);
            return new ResponseEntity<>(userInDb,HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.NOT_MODIFIED);
        }
    }

    public void saveOldUser(User user) {
        userRepository.save(user);
    }


}
