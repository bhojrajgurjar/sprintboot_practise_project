package com.bhojCreation.newJournalApp.service;

import com.bhojCreation.newJournalApp.entity.JournalEntry;
import com.bhojCreation.newJournalApp.entity.User;
import com.bhojCreation.newJournalApp.respository.JournalEntryRepository;
import com.bhojCreation.newJournalApp.respository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    public ResponseEntity<?> getALlJournalEntriesOfUser(String username) {
        User user = userRepository.findByUsername(username);
        List<JournalEntry> all = user.getJournalEntries();
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @Transactional
    public ResponseEntity<JournalEntry> saveEntry(JournalEntry journalEntry, String username){
        try {
            User user = userRepository.findByUsername(username);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.saveUser(user);
            return new ResponseEntity<>(journalEntry,HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
    private void saveEntry(JournalEntry oldEntry) {
        journalEntryRepository.save(oldEntry);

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
            Optional<JournalEntry> journalEntry = journalEntryRepository.findById(id);
            if(journalEntry.isPresent()){
                return new ResponseEntity<>(journalEntry.get(),HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
    }

    @Transactional
    public ResponseEntity<?> deleteById(ObjectId id, String username) {
        try {
            User user = userRepository.findByUsername(username);
            user.getJournalEntries().removeIf(x->x.getId().equals(id));
            userService.saveUser(user);
            Optional<JournalEntry> entry = journalEntryRepository.findById(id);
            if(entry.isPresent()){
                journalEntryRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }else{
                return new ResponseEntity<>("Unsuccessful",HttpStatus.NOT_FOUND);
            }
        }catch (Exception e)  {
            e.printStackTrace();
            return new ResponseEntity<>("Unsuccessful",HttpStatus.BAD_REQUEST);
        }
    }

    @Transactional
    public ResponseEntity<JournalEntry> updateById(String username, ObjectId id, JournalEntry newEntry) {
        User user = userRepository.findByUsername(username);
        JournalEntry oldEntry = journalEntryRepository.findById(id).orElse(null);
        if(oldEntry!=null){
            oldEntry.setTittle(newEntry.getTittle()!=null && newEntry.getTittle()!=""? newEntry.getTittle() : oldEntry.getTittle());
            oldEntry.setContent(newEntry.getContent()!=null && newEntry.getContent()!=""? newEntry.getContent() : oldEntry.getContent());

            saveEntry(oldEntry);
            return new ResponseEntity<>(oldEntry,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }




}
