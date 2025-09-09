package com.example.happymop.controller;

import com.example.happymop.model.Booking;
import com.example.happymop.model.Worker;
import com.example.happymop.service.BookingService;
import com.example.happymop.service.WorkerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/worker-dashboard")
public class WorkerDashboardController {
    
    private final BookingService bookingService;
    private final WorkerService workerService;
    
    public WorkerDashboardController(BookingService bookingService, WorkerService workerService) {
        this.bookingService = bookingService;
        this.workerService = workerService;
    }
    
    @GetMapping("/bookings/{workerName}")
    public ResponseEntity<List<Booking>> getWorkerBookings(@PathVariable String workerName) {
        List<Booking> bookings = bookingService.getBookingsByWorker(workerName);
        return ResponseEntity.ok(bookings);
    }
    
    @PostMapping("/authenticate")
    public ResponseEntity<Worker> authenticateWorker(@RequestBody WorkerLoginRequest request) {
        Worker worker = workerService.authenticateWorker(request.getName(), request.getPassword());
        if (worker == null) {
            return ResponseEntity.status(401).build(); // Unauthorized
        }
        return ResponseEntity.ok(worker);
    }
    
    @GetMapping("/worker/{workerName}")
    public ResponseEntity<Worker> getWorkerInfo(@PathVariable String workerName) {
        Worker worker = workerService.getWorkerByName(workerName);
        if (worker == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(worker);
    }
    
    // Inner class for login request
    public static class WorkerLoginRequest {
        private String name;
        private String password;
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
    
    @PutMapping("/booking/{bookingId}/status")
    public ResponseEntity<Booking> updateBookingStatus(
            @PathVariable Long bookingId, 
            @RequestBody String status) {
        Booking updated = bookingService.updateBookingStatus(bookingId, status);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }
    
    @PutMapping("/booking/{bookingId}/complete")
    public ResponseEntity<Booking> completeBooking(@PathVariable Long bookingId) {
        Booking updated = bookingService.updateBookingStatus(bookingId, "completed");
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }
}
