package com.example.service;

import com.example.entity.*;
import com.example.repository.CustomerRepository;
import com.example.repository.ReservationRepository;
import com.example.repository.RoomRepository;
import com.example.jwt.JWTProvider;
import com.example.role.ReservationStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Optional;

@Service
public class ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private JWTProvider jwtProvider;

    // Đặt phòng mới
    public Reservation bookRoom(Long roomId, HttpServletRequest request) {
        // Lấy token từ Header Authorization
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return null;
        }
        String token = authHeader.substring(7);
        String email = jwtProvider.getEmailFromToken(token);

        // Tìm customer đang đăng nhập
        Customer customer = customerRepository.findByEmail(email);
        if (customer == null) return null;

        // Tìm room theo id
        Optional<Room> optionalRoom = roomRepository.findById(roomId);
        if (optionalRoom.isEmpty()) return null;
        Room room = optionalRoom.get();

        // Tạo reservation
        Reservation reservation = Reservation.builder()
                .customer(customer)
                .room(room)
                .status(ReservationStatus.PENDING)
                .build();

        // Lưu vào DB
        Reservation saved = reservationRepository.save(reservation);

        // Cập nhật reservation của Room
        room.setReservation(saved);
        roomRepository.save(room);

        return saved;
    }

    // Hủy đặt phòng
    public boolean cancelReservation(Long id) {
        Optional<Reservation> optional = reservationRepository.findById(id);
        if (optional.isPresent()) {
            Reservation reservation = optional.get();
            if (reservation.getStatus() == ReservationStatus.PENDING) {
                reservation.setStatus(ReservationStatus.CANCELLED);

                // Cập nhật lại room.reservation = null
                Room room = reservation.getRoom();
                if (room != null) {
                    room.setReservation(null);
                    roomRepository.save(room);
                }

                reservationRepository.save(reservation);
                return true;
            }
        }
        return false;
    }

    // Lấy danh sách đặt phòng (Admin)
    public Page<Reservation> getAllReservations(Pageable pageable) {
        return reservationRepository.findAll(pageable);
    }

    // Xác nhận đặt phòng (Admin)
    public boolean confirmReservation(Long id) {
        Optional<Reservation> optional = reservationRepository.findById(id);
        if (optional.isPresent()) {
            Reservation reservation = optional.get();
            if (reservation.getStatus() == ReservationStatus.PENDING) {
                reservation.setStatus(ReservationStatus.CONFIRMED);
                reservationRepository.save(reservation);
                return true;
            }
        }
        return false;
    }
}
