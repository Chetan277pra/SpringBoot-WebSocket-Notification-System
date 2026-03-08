package com.chetandev.realtimenotifications.controller;

import com.chetandev.realtimenotifications.dto.ChannelEvent;
import com.chetandev.realtimenotifications.dto.NotificationDto;
import com.chetandev.realtimenotifications.service.NotificationService;
import com.chetandev.realtimenotifications.service.SubscriptionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final SubscriptionService subscriptionService;

    public NotificationController(NotificationService notificationService,
                                  SubscriptionService subscriptionService) {
        this.notificationService = notificationService;
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/publish")
    public String publish(@RequestBody ChannelEvent event) {
        var subscribers = subscriptionService.getSubscribers(event.getChannelId());

        NotificationDto dto = new NotificationDto(
                "New video: " + event.getVideoTitle(),
                event.getChannelId()
        );

        notificationService.broadcastToSubscribers(subscribers, dto);
        return "Notification sent to " + subscribers.size() + " subscribers.";
    }
}