package com.example.shipment.service;

import com.example.shipment.dto.ShipmentDTO;
import java.util.List;

public interface ShipmentService {
    ShipmentDTO createShipment(ShipmentDTO shipmentDTO);
    List<ShipmentDTO> getAllShipments();
    ShipmentDTO getShipmentById(Long id);
    ShipmentDTO updateShipment(Long id, ShipmentDTO shipmentDTO);
    void deleteShipment(Long id);
}
