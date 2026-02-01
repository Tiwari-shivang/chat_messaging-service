package com.chat.messaging.DTOs;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class CreateRoomReq {
    private List<UUID> participants;
    private Date createdAt, lastMessageAt;
    private UUID lastMessageId;
    private String lastMessageContent;
}
