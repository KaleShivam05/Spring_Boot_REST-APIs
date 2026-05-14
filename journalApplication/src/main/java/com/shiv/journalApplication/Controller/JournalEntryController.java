package com.shiv.journalApplication.Controller;

import com.shiv.journalApplication.Entry.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Journal")
public class JournalEntryController
{
    private Map<Long, JournalEntry> journalentries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getall()             // localhost:8080/Journal  GET
    {
        return new ArrayList<>(journalentries.values());
    }

    @PostMapping                                   // localhost:8080/Journal  POST
    public boolean creatEntry(@RequestBody JournalEntry myEntry)
    {
        journalentries.put(myEntry.getId(), myEntry);
        return true;
    }

    @GetMapping("/id/{myId}")                      // localhost:8080/Journal/id/1  GET
    public JournalEntry getJournalEntryById(@PathVariable Long myId)
    {
        return journalentries.get(myId);
    }

    @DeleteMapping("/id/{myId}")                    // localhost:8080/Journal/id/1  DELET
    public JournalEntry deleteJournalEntryById(@PathVariable Long myId)
    {
        return journalentries.remove(myId);
    }

    @PutMapping("/id/{myId}")                       // localhost:8080/Journal/id/1  PUT
    public JournalEntry updateJournalEntryById(@PathVariable Long myId, @RequestBody JournalEntry myEntry)
    {
        return journalentries.put(myId, myEntry);
    }
}
