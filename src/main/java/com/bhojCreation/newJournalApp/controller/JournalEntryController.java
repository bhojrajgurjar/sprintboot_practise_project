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
    @GetMapping("getAll")
    public ResponseEntity<?> GetAllJournalEntriesOfUser(){
        return journalEntryService.getALlJournalEntriesOfUser();
    }
    @PostMapping("create-entry")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry journalEntry){
       return journalEntryService.saveEntry(journalEntry);
    }
    @GetMapping("get/id/{id}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId id){
        return journalEntryService.findById(id);
    }
    @DeleteMapping("/delete/id/{id}")
    public ResponseEntity<?> deleteById(@PathVariable ObjectId id){

        return journalEntryService.deleteById(id);

    }

    @PutMapping("update/id/{id}")
    public ResponseEntity<JournalEntry> updateById(@PathVariable ObjectId id,@RequestBody JournalEntry entry){
        return journalEntryService.updateById(id,entry);
    }


}
