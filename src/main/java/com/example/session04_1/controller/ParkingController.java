package com.example.session04_1.controller;

import com.example.session04_1.dto.TicketRequest;
import com.example.session04_1.dto.TicketResponse;
import com.example.session04_1.response.ApiResponse;
import com.example.session04_1.service.ParkingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(
            @RequestBody TicketRequest request){

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Check in successfully",
                        parkingService.checkIn(request)
                )
        );
    }

    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(
            @PathVariable Long vehicleId){

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Check out successfully",
                        parkingService.checkOut(vehicleId)
                )
        );
    }
}