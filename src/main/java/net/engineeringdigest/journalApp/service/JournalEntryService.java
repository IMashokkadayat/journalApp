package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.Repository.JournalEntryRepository;
import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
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
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName) {

      try{
          journalEntry.setDate(LocalDateTime.now());
          User user = userService.findByUsername(userName);
          JournalEntry saved = journalEntryRepository.save(journalEntry);

          user.getJournalentries().add(saved);
          userService.saveEntry(user);
      }catch(Exception e){
          System.out.println(e);
          throw new RuntimeException("An error occurred while saving entry",e );
      }
    }
    public void saveEntry(JournalEntry journalEntry) {

        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional< JournalEntry> findById(ObjectId id) {
        return journalEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id, String userName) {
        User user = userService.findByUsername(userName);
        user.getJournalentries().removeIf(j -> j.getId().equals(id));
        userService.saveEntry(user);
        journalEntryRepository.deleteById(id);

    }


}
