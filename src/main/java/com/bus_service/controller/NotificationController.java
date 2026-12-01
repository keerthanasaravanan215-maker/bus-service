package com.bus_service.controller;
import com.bus_service.service.NotificationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService
    ) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public String sendNotification() {

        notificationService.sendBookingConfirmation(
                1L,
                101L
        );

        return "Notification sent successfully";
    }
}