package com.journal.journalApp.controller;

import com.journal.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



//@RestController
//@RequestMapping("/_journal")
//public class JournalEntryController {
//    private Map<String, JournalEntry> JournalEntries = new HashMap();
//
//    @GetMapping
//    public List<JournalEntry> getAll(){
//        return new ArrayList<>(JournalEntries.values());
//    }
//
//    @PostMapping
//    public boolean createEntry(@RequestBody JournalEntry myEntry){
//        JournalEntries.put(myEntry.getId(),myEntry);
//        return true;
//    }
//
//    @GetMapping("id/{myId}")
//    public JournalEntry getJournalEntryById(@PathVariable String myId){
//        return JournalEntries.get(myId);
//    }
//
//    @DeleteMapping("id/{myId}")
//    public JournalEntry deleteJournalEntryById(@PathVariable String myId){
//        return JournalEntries.remove(myId);
//    }
//
//    @PutMapping("id/{id}")
//    public JournalEntry updateJournalById(@PathVariable String id,@RequestBody JournalEntry myEntry){
//        return JournalEntries.put(id,myEntry);
//    }
//
//}
