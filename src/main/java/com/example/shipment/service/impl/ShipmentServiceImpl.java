package com.example.shipment.service.impl;

import com.example.shipment.dto.ShipmentDTO;
import com.example.shipment.entity.Shipment;
import com.example.shipment.exception.ResourceNotFoundException;
import com.example.shipment.repository.ShipmentRepository;
import com.example.shipment.service.ShipmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentServiceImpl(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    @Override
    public ShipmentDTO createShipment(ShipmentDTO shipmentDTO) {
        Shipment shipment = mapToEntity(shipmentDTO);
        Shipment savedShipment = shipmentRepository.save(shipment);
        return mapToDTO(savedShipment);
    }

    @Override
    public List<ShipmentDTO> getAllShipments() {
        List<Shipment> shipments = shipmentRepository.findAll();
        return shipments.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ShipmentDTO getShipmentById(Long id) {
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));
        return mapToDTO(shipment);
    }

    @Override
    public ShipmentDTO updateShipment(Long id, ShipmentDTO shipmentDTO) {
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));

        shipment.setShipmentName(shipmentDTO.getShipmentName());
        shipment.setOrigin(shipmentDTO.getOrigin());
        shipment.setDestination(shipmentDTO.getDestination());
        shipment.setShipmentDate(shipmentDTO.getShipmentDate());
        shipment.setDeliveryDate(shipmentDTO.getDeliveryDate());
        shipment.setStatus(shipmentDTO.getStatus());
        shipment.setWeight(shipmentDTO.getWeight());

        Shipment updatedShipment = shipmentRepository.save(shipment);
        return mapToDTO(updatedShipment);
    }

    @Override
    public void deleteShipment(Long id) {
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));
        shipmentRepository.delete(shipment);
    }

    // Helper methods for mapping
    private ShipmentDTO mapToDTO(Shipment shipment) {
        return new ShipmentDTO(
                shipment.getShipmentId(),
                shipment.getShipmentName(),
                shipment.getOrigin(),
                shipment.getDestination(),
                shipment.getShipmentDate(),
                shipment.getDeliveryDate(),
                shipment.getStatus(),
                shipment.getWeight()
        );
    }

    private Shipment mapToEntity(ShipmentDTO dto) {
        Shipment shipment = new Shipment();
        shipment.setShipmentName(dto.getShipmentName());
        shipment.setOrigin(dto.getOrigin());
        shipment.setDestination(dto.getDestination());
        shipment.setShipmentDate(dto.getShipmentDate());
        shipment.setDeliveryDate(dto.getDeliveryDate());
        shipment.setStatus(dto.getStatus());
        shipment.setWeight(dto.getWeight());
        return shipment;
    }
}
