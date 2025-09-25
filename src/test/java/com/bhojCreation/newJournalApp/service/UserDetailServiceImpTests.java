package com.bhojCreation.newJournalApp.service;

import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.respository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;


public class UserDetailServiceImpTests {

    @InjectMocks
    private UserDetailServiceImp userDetailServiceImp;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    void setup(){
        MockitoAnnotations.initMocks(this);
    }
    @Test
    public void testLoadUserByUsername(){
        List<String> rolesList = Arrays.asList("USER");
        User userEntity = new User();
        userEntity.setUsername("Ram");
        userEntity.setPassword("Ram");
        userEntity.setRoles(rolesList);
        when(userRepository.findByUsername(ArgumentMatchers.anyString())).thenReturn(userEntity);
        UserDetails user = userDetailServiceImp.loadUserByUsername("Ram");
        Assertions.assertNotNull(user);
    }
}
