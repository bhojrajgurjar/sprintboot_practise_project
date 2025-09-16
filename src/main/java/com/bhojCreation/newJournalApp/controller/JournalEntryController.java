package com.bhojCreation.newJournalApp.controller;

import com.bhojCreation.newJournalApp.entity.JournalEntry;
import com.bhojCreation.newJournalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;
    @GetMapping("getAll/{username}")
    public ResponseEntity<?> GetAllJournalEntriesOfUser(@PathVariable String username){
        return journalEntryService.getALlJournalEntriesOfUser(username);
    }
    @PostMapping("/create/{username}")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry journalEntry,@PathVariable String username){
       return journalEntryService.saveEntry(journalEntry,username);
    }
    @GetMapping("/{username}/id/{id}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId id,@PathVariable String username){
        return journalEntryService.findById(id);
    }
    @DeleteMapping("/delete/{username}/id/{id}")
    public ResponseEntity<?> deleteById(@PathVariable ObjectId id,@PathVariable String username){

        return journalEntryService.deleteById(id,username);

    }

    @PutMapping("update/{username}/id/{id}")
    public ResponseEntity<JournalEntry> updateById(@PathVariable ObjectId id,@RequestBody JournalEntry entry, @PathVariable String username){
        return journalEntryService.updateById(username,id,entry);
    }


}
