package com.example.happymop.controller;

import com.example.happymop.model.Notification;
import com.example.happymop.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/notifications")
public class NotificationController {
    
    private final NotificationService notificationService;
    
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    
    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }
    
    @GetMapping("/booking/{bookingId}")
    public List<Notification> getNotificationsByBooking(@PathVariable Long bookingId) {
        return notificationService.getNotificationsByBooking(bookingId);
    }
    
    @GetMapping("/customer/{customerPhone}")
    public List<Notification> getNotificationsByCustomer(@PathVariable String customerPhone) {
        return notificationService.getNotificationsByCustomer(customerPhone);
    }
}
