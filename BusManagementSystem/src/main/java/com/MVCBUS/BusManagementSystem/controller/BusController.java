package com.MVCBUS.BusManagementSystem.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.MVCBUS.BusManagementSystem.Entity.Bus;
import com.MVCBUS.BusManagementSystem.Service.BusService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class BusController {

    @Autowired
    private BusService busService;

    
    @GetMapping("/buses/search")
    public ResponseEntity<List<Bus>> searchBuses(
        @RequestParam(required = false) String source,
        @RequestParam(required = false) String destination,
        @RequestParam(required = false) String date) {

        System.out.println("Received request: source=" + source + ", destination=" + destination + ", date=" + date);

       
        if (source == null || source.isEmpty() || 
            destination == null || destination.isEmpty() || 
            date == null || date.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }

        List<Bus> buses = busService.searchBuses(source, destination, date);
        return buses.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(buses);
    }

   
    @PostMapping("/buses")
    public ResponseEntity<Bus> addBus(@RequestBody Bus bus) {
        Bus savedBus = busService.addBus(bus);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBus);
    }

 
    @GetMapping("/buses")
    public List<Bus> getAllBuses() {
        return busService.getAllBuses();
    }

    @GetMapping("/buses/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable Long id) {
        Optional<Bus> bus = busService.getBusById(id);
        return bus.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    
    @DeleteMapping("/buses/{id}")
    public ResponseEntity<?> deleteBus(@PathVariable Long id) {
        try {
            busService.deleteBus(id);
            return ResponseEntity.ok("Bus deleted successfully");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bus not found");
        } catch (Exception e) {
            System.err.println("Error deleting bus: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting bus: " + e.getMessage());
        }
    }
}
