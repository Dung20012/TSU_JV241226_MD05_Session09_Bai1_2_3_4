package com.example.controller;

import com.example.dto.request.RoomServiceDTO;
import com.example.entity.RoomServiceEntity;
import com.example.service.RoomServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/services") // endpoint dành cho ADMIN
public class RoomServiceController {
    @Autowired
    private RoomServiceService roomServiceService;

    // Lấy danh sách dịch vụ
    @GetMapping
    public ResponseEntity<Page<RoomServiceEntity>> getAllServices(Pageable pageable) {
        return new ResponseEntity<>(roomServiceService.getAllServices(pageable), HttpStatus.OK);
    }

    // Thêm dịch vụ
    @PostMapping("/add")
    public ResponseEntity<RoomServiceEntity> addService(@RequestBody RoomServiceDTO serviceDTO) {
        return new ResponseEntity<>(roomServiceService.addService(serviceDTO), HttpStatus.CREATED);
    }

    // Sửa dịch vụ
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> updateService(@PathVariable Long id, @RequestBody RoomServiceDTO serviceDTO) {
        RoomServiceEntity updated = roomServiceService.updateService(id, serviceDTO);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Service not found", HttpStatus.NOT_FOUND);
        }
    }

    // Xóa dịch vụ
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteService(@PathVariable Long id) {
        if (roomServiceService.deleteService(id)) {
            return new ResponseEntity<>("Service deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Service not found", HttpStatus.NOT_FOUND);
        }
    }
}
