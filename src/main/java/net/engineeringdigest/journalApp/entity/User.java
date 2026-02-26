package net.engineeringdigest.journalApp.entity;


import com.sun.istack.internal.NotNull;
import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "User")
@Data
public class User {
    @Id
    private ObjectId id;
    @Indexed(unique=true)
    @NotNull
    private String username;
    @NotNull
    private String password;

    @DBRef
    private List<JournalEntry> journalentries = new ArrayList<>();

    private List<String> roles;


}
