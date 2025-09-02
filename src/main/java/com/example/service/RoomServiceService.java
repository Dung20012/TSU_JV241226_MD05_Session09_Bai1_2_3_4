package com.example.service;

import com.example.dto.request.RoomServiceDTO;
import com.example.entity.RoomServiceEntity;
import com.example.repository.RoomServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoomServiceService {
    @Autowired
    private RoomServiceRepository roomServiceRepository;

    // Thêm dịch vụ mới
    public RoomServiceEntity addService(RoomServiceDTO serviceDTO) {
        RoomServiceEntity service = RoomServiceEntity.builder()
                .name(serviceDTO.getName())
                .price(serviceDTO.getPrice())
                .build();
        return roomServiceRepository.save(service);
    }

    // Cập nhật dịch vụ
    public RoomServiceEntity updateService(Long id, RoomServiceDTO serviceDTO) {
        Optional<RoomServiceEntity> optional = roomServiceRepository.findById(id);
        if (optional.isPresent()) {
            RoomServiceEntity service = optional.get();
            service.setName(serviceDTO.getName());
            service.setPrice(serviceDTO.getPrice());
            return roomServiceRepository.save(service);
        }
        return null;
    }

    // Xóa dịch vụ
    public boolean deleteService(Long id) {
        if (roomServiceRepository.existsById(id)) {
            roomServiceRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Lấy danh sách dịch vụ (có phân trang)
    public Page<RoomServiceEntity> getAllServices(Pageable pageable) {
        return roomServiceRepository.findAll(pageable);
    }
}
