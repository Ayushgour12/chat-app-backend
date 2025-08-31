package com.substring.chat.services;

import com.substring.chat.entities.Message;
import com.substring.chat.entities.Room;
import com.substring.chat.exceptions.RoomNotFoundException;
import com.substring.chat.repositories.RoomRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // 1. Create Room
    public Room createRoom(String roomId) {
        if (roomRepository.findByRoomId(roomId).isPresent()) {
            throw new RuntimeException("Room already exists!");
        }
        Room room = new Room();
        room.setRoomId(roomId);
        return roomRepository.save(room);
    }

    // 2. Get Room by ID
    public Room getRoom(String roomId) {
        return roomRepository.findByRoomId(roomId)
                .orElseThrow(() -> new RoomNotFoundException("Room not found!"));
    }

    // 3. Get Paginated Messages
    public List<Message> getMessages(String roomId, int page, int size) {
        Room room = getRoom(roomId); // Reuse existing method
        List<Message> messages = room.getMessages();
        int start = Math.max(0, messages.size() - (page + 1) * size);
        int end = Math.min(messages.size(), start + size);
        return messages.subList(start, end);
    }
}