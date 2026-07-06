package com.example.session04_1.service;

import com.example.session04_1.dto.VehicleCreateRequest;
import com.example.session04_1.dto.VehicleResponse;
import com.example.session04_1.entity.Vehicle;
import com.example.session04_1.repository.VehicleRepository;
import com.example.session04_1.response.PageResponse;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle createVehicle(VehicleCreateRequest request){

        Vehicle vehicle = new Vehicle();

        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setType(request.getVehicleType());

        return vehicleRepository.save(vehicle);
    }

    public PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword){

        if(page<0){
            page=0;
        }

        Sort sort = Sort.unsorted();

        if(sortBy!=null && !sortBy.isBlank()
                && direction!=null && !direction.isBlank()){

            sort=direction.equalsIgnoreCase("ASC")
                    ? Sort.by(sortBy).ascending()
                    : Sort.by(sortBy).descending();
        }

        Pageable pageable=PageRequest.of(page,size,sort);

        Page<VehicleResponse> vehiclePage=
                vehicleRepository.findAllByKeyword(keyword,pageable);

        return new PageResponse<>(
                vehiclePage.getContent(),
                vehiclePage.getNumber(),
                vehiclePage.getSize(),
                vehiclePage.getTotalElements(),
                vehiclePage.getTotalPages(),
                vehiclePage.isLast()
        );
    }
}