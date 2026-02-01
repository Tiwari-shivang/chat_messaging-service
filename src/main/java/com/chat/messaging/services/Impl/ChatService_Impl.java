package com.chat.messaging.services.Impl;

import com.chat.messaging.DTOs.CreateRoomReq;
import com.chat.messaging.models.RoomModel;
import com.chat.messaging.repositories.RoomRepository;
import com.chat.messaging.services.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService_Impl implements ChatService {

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public RoomModel createRoom(CreateRoomReq request){
        RoomModel room = new RoomModel();
        room.setParticipants(request.getParticipants());
        room.setCreatedAt(request.getCreatedAt());
        room.setLastMessageAt(request.getLastMessageAt());
        room.setLastMessageId(request.getLastMessageId());
        room.setLastMessageContent(request.getLastMessageContent());
        roomRepository.save(room);
        return room;
    }
}
