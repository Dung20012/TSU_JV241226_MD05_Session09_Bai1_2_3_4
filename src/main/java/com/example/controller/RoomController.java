package com.example.controller;

import com.example.dto.request.RoomDTO;
import com.example.entity.Room;
import com.example.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/rooms") // endpoint dành cho ADMIN
public class RoomController {
    @Autowired
    private RoomService roomService;

    // Lấy danh sách phòng (phân trang)
    @GetMapping
    public ResponseEntity<Page<Room>> getAllRooms(Pageable pageable) {
        return new ResponseEntity<>(roomService.getAllRooms(pageable), HttpStatus.OK);
    }

    // Thêm phòng
    @PostMapping("/add")
    public ResponseEntity<Room> addRoom(@RequestBody RoomDTO roomDTO) {
        return new ResponseEntity<>(roomService.addRoom(roomDTO), HttpStatus.CREATED);
    }

    // Cập nhật phòng
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> updateRoom(@PathVariable Long id, @RequestBody RoomDTO roomDTO) {
        Room room = roomService.updateRoom(id, roomDTO);
        if (room != null) {
            return new ResponseEntity<>(room, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Room not found", HttpStatus.NOT_FOUND);
        }
    }

    // Xóa phòng
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRoom(@PathVariable Long id) {
        if (roomService.deleteRoom(id)) {
            return new ResponseEntity<>("Room deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Room not found", HttpStatus.NOT_FOUND);
        }
    }
}
