package com.example.session04_1.service;

import com.example.session04_1.dto.TicketRequest;
import com.example.session04_1.dto.TicketResponse;
import com.example.session04_1.entity.ParkingTicket;
import com.example.session04_1.entity.Vehicle;
import com.example.session04_1.entity.Zone;
import com.example.session04_1.repository.ParkingTicketRepository;
import com.example.session04_1.repository.VehicleRepository;
import com.example.session04_1.repository.ZoneRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ParkingService {

    private final ParkingTicketRepository parkingTicketRepository;
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;

    public ParkingService(ParkingTicketRepository parkingTicketRepository,
                          VehicleRepository vehicleRepository,
                          ZoneRepository zoneRepository) {

        this.parkingTicketRepository = parkingTicketRepository;
        this.vehicleRepository = vehicleRepository;
        this.zoneRepository = zoneRepository;
    }

    @Transactional
    public TicketResponse checkIn(TicketRequest request){

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        Zone zone = zoneRepository.findById(request.getZoneId())
                .orElseThrow(() -> new RuntimeException("Zone not found"));

        if(zone.getOccupiedSpots() >= zone.getCapacity()){
            throw new RuntimeException("Zone is full");
        }

        ParkingTicket ticket = new ParkingTicket();

        ticket.setVehicle(vehicle);
        ticket.setZone(zone);
        ticket.setCheckInTime(LocalDateTime.now());

        zone.setOccupiedSpots(zone.getOccupiedSpots()+1);

        zoneRepository.save(zone);
        parkingTicketRepository.save(ticket);

        return new TicketResponse(
                ticket.getId(),
                vehicle.getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Transactional
    public TicketResponse checkOut(Long vehicleId){

        ParkingTicket ticket = parkingTicketRepository
                .findFirstByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(vehicleId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setCheckOutTime(LocalDateTime.now());

        Zone zone = ticket.getZone();

        zone.setOccupiedSpots(zone.getOccupiedSpots()-1);

        zoneRepository.save(zone);
        parkingTicketRepository.save(ticket);

        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }
}