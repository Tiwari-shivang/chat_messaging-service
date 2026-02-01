package com.chat.messaging.repositories;

import com.chat.messaging.models.RoomModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface RoomRepository extends MongoRepository<RoomModel, UUID> {
}
