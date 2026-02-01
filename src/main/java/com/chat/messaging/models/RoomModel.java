package com.chat.messaging.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "rooms")
public class RoomModel {
    @Id
    private UUID roomId = UUID.randomUUID();

    private List<UUID> participants;
    private Date createdAt, lastMessageAt;
    private UUID lastMessageId;
    private String lastMessageContent;
}
