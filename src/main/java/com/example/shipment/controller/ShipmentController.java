package com.example.shipment.controller;

import com.example.shipment.dto.ShipmentDTO;
import com.example.shipment.service.ShipmentService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    // Create Shipment
    @PostMapping
    public ResponseEntity<ShipmentDTO> createShipment(@Valid @RequestBody ShipmentDTO shipmentDTO) {
        ShipmentDTO savedShipment = shipmentService.createShipment(shipmentDTO);
        return new ResponseEntity<>(savedShipment, HttpStatus.CREATED);
    }

    // Get All Shipments
    @GetMapping
    public ResponseEntity<List<ShipmentDTO>> getAllShipments() {
        return ResponseEntity.ok(shipmentService.getAllShipments());
    }

    // Get Shipment By ID
    @GetMapping("/{id}")
    public ResponseEntity<ShipmentDTO> getShipmentById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(shipmentService.getShipmentById(id));
    }

    // Update Shipment
    @PutMapping("/{id}")
    public ResponseEntity<ShipmentDTO> updateShipment(@PathVariable("id") Long id,
                                                      @Valid @RequestBody ShipmentDTO shipmentDTO) {
        ShipmentDTO updatedShipment = shipmentService.updateShipment(id, shipmentDTO);
        return ResponseEntity.ok(updatedShipment);
    }

    // Delete Shipment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteShipment(@PathVariable("id") Long id) {
        shipmentService.deleteShipment(id);
        return ResponseEntity.ok("Shipment entity deleted successfully.");
    }
}