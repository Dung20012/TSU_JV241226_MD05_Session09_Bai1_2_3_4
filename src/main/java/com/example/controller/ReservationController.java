package com.example.controller;

import com.example.entity.Reservation;
import com.example.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    @Autowired
    private ReservationService reservationService;

    // Đặt phòng (USER)
    @PostMapping("/book/{roomId}")
    public ResponseEntity<?> bookRoom(@PathVariable Long roomId, HttpServletRequest request) {
        Reservation reservation = reservationService.bookRoom(roomId, request);
        if (reservation != null) {
            return new ResponseEntity<>(reservation, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Booking failed", HttpStatus.BAD_REQUEST);
        }
    }

    // Hủy đặt phòng (USER + ADMIN, nếu status = PENDING)
    @PutMapping("/cancel/{id}")
    public ResponseEntity<?> cancelReservation(@PathVariable Long id) {
        if (reservationService.cancelReservation(id)) {
            return new ResponseEntity<>("Reservation cancelled successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Cancel failed", HttpStatus.BAD_REQUEST);
        }
    }

    // Admin: lấy danh sách đặt phòng
    @GetMapping
    public ResponseEntity<Page<Reservation>> getAllReservations(Pageable pageable) {
        return new ResponseEntity<>(reservationService.getAllReservations(pageable), HttpStatus.OK);
    }

    // Admin: xác nhận đặt phòng
    @PutMapping("/confirm/{id}")
    public ResponseEntity<?> confirmReservation(@PathVariable Long id) {
        if (reservationService.confirmReservation(id)) {
            return new ResponseEntity<>("Reservation confirmed", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Confirm failed", HttpStatus.BAD_REQUEST);
        }
    }
}
