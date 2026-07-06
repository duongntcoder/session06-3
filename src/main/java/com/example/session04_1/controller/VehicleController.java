package com.example.session04_1.controller;

import com.example.session04_1.dto.VehicleCreateRequest;
import com.example.session04_1.dto.VehicleResponse;
import com.example.session04_1.response.ApiResponse;
import com.example.session04_1.response.PageResponse;
import com.example.session04_1.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService){
        this.vehicleService=vehicleService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody VehicleCreateRequest request){

        vehicleService.createVehicle(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Vehicle created successfully",
                        null
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getAll(

            @RequestParam(defaultValue="0") int page,

            @RequestParam(defaultValue="10") int size,

            @RequestParam(required=false) String sortBy,

            @RequestParam(required=false) String direction,

            @RequestParam(required=false) String keyword){

        PageResponse<VehicleResponse> data=
                vehicleService.getPagedVehicles(
                        page,
                        size,
                        sortBy,
                        direction,
                        keyword
                );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Get vehicles successfully",
                        data
                )
        );
    }
}