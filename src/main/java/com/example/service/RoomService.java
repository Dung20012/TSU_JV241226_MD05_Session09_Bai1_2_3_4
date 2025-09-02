package com.example.service;

import com.example.dto.request.RoomDTO;
import com.example.entity.Room;
import com.example.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;

    // thêm phòng mới
    public Room addRoom(RoomDTO roomDTO) {
        Room room = Room.builder()
                .roomName(roomDTO.getRoomName())
                .type(roomDTO.getType())
                .price(roomDTO.getPrice())
                .reservation(null)
                .build();
        return roomRepository.save(room);
    }

    // update phòng
    public Room updateRoom(Long id, RoomDTO roomDTO) {
        Optional<Room> optionalRoom = roomRepository.findById(id);
        if (optionalRoom.isPresent()) {
            Room room = optionalRoom.get();
            room.setRoomName(roomDTO.getRoomName());
            room.setType(roomDTO.getType());
            room.setPrice(roomDTO.getPrice());
            return roomRepository.save(room);
        }
        return null;
    }

    // delete phòng
    public boolean deleteRoom(Long id) {
        if (roomRepository.existsById(id)) {
            roomRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // lấy danh sách phòng (phân trang)
    public Page<Room> getAllRooms(Pageable pageable) {
        return roomRepository.findAll(pageable);
    }
}
