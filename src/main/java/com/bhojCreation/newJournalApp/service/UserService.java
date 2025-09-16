package com.bhojCreation.newJournalApp.service;

import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.respository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<User> saveUser(User user){
        try {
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

    public ResponseEntity<?> deleteById(ObjectId id) {
        try {
            Optional<User> user = userRepository.findById(id);
            if(user.isPresent()){
                userRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }else{
                return new ResponseEntity<>("Unsuccessful",HttpStatus.NOT_FOUND);
            }
        }catch (Exception e)  {
            e.printStackTrace();
            return new ResponseEntity<>("Unsuccessful",HttpStatus.BAD_REQUEST);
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
        User userInDb = userRepository.findByUsername(user.getUsername());
        if(userInDb!=null){
            userInDb.setPassword(user.getPassword());
            userInDb.setUsername(user.getUsername());
            saveUser(userInDb);
            return new ResponseEntity<>(userInDb,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
