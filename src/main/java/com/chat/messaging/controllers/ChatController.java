package com.chat.messaging.controllers;

import com.chat.messaging.DTOs.CreateRoomReq;
import com.chat.messaging.services.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {
    @Autowired
    private ChatService chatService;

    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody CreateRoomReq request){
        return ResponseEntity.ok(chatService.createRoom(request));
    }
}
