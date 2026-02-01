package com.chat.messaging.services;

import com.chat.messaging.DTOs.CreateRoomReq;
import com.chat.messaging.models.RoomModel;

public interface ChatService {
    RoomModel createRoom(CreateRoomReq request);
}
