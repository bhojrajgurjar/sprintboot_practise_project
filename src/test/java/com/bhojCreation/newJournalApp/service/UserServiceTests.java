package com.bhojCreation.newJournalApp.service;

import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.respository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTests {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;
    @Test
    public void testFindByUsername(){
        assertEquals(4,2+2);
        assertNotNull(userRepository.findByUsername("Arun"));
    }
    @Test
    @Disabled
    public void testSaveUser(){
        User user = new User();
        user.setUsername("Ruhi");
        ResponseEntity<User> userResponseEntity = userService.saveUser(user);

        assertNotNull(userResponseEntity);
    }
}
