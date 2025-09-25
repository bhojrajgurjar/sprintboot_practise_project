package com.bhojCreation.newJournalApp.service;

import com.bhojCreation.newJournalApp.entity.JournalEntry;
import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.respository.JournalEntryRepository;
import com.bhojCreation.newJournalApp.respository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    public ResponseEntity<?> getALlJournalEntriesOfUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        List<JournalEntry> all = user.getJournalEntries();
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
    @Transactional
    public ResponseEntity<JournalEntry> saveEntry(JournalEntry journalEntry){
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userRepository.findByUsername(username);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.saveOldUser(user);
            return new ResponseEntity<>(journalEntry,HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    public ResponseEntity<?> getAll(){

        List<JournalEntry> all = journalEntryRepository.findAll();
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<JournalEntry> findById(ObjectId id) {

        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userRepository.findByUsername(username);
            List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(id)).collect(Collectors.toList());
            if(!collect.isEmpty()){
                Optional<JournalEntry> journalEntry = journalEntryRepository.findById(id);
                if(journalEntry.isPresent()){
                    return new ResponseEntity<>(journalEntry.get(),HttpStatus.OK);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Transactional
    public ResponseEntity<?> deleteById(ObjectId id) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userRepository.findByUsername(username);
            boolean removed = user.getJournalEntries().removeIf(x->x.getId().equals(id));
            if(removed){
                userService.saveOldUser(user);
                Optional<JournalEntry> entry = journalEntryRepository.findById(id);
                if(entry.isPresent()){
                    journalEntryRepository.deleteById(id);
                    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
                }
            }
        }catch (Exception e)  {
            e.printStackTrace();
            return new ResponseEntity<>("Unsuccessful",HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>("Unsuccessful",HttpStatus.NOT_FOUND);
    }

    @Transactional
    public ResponseEntity<JournalEntry> updateById(ObjectId id, JournalEntry newEntry) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(id)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            JournalEntry oldEntry = journalEntryRepository.findById(id).orElse(null);
            if(oldEntry!=null){
                oldEntry.setTittle(newEntry.getTittle()!=null && newEntry.getTittle()!=""? newEntry.getTittle() : oldEntry.getTittle());
                oldEntry.setContent(newEntry.getContent()!=null && newEntry.getContent()!=""? newEntry.getContent() : oldEntry.getContent());

                saveEntry(oldEntry);
                return new ResponseEntity<>(oldEntry,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



}
