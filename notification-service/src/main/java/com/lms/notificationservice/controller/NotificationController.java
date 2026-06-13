package com.lms.notificationservice.controller;

import com.lms.notificationservice.entity.Notification;
import com.lms.notificationservice.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // Send notification
    @PostMapping
    public ResponseEntity<Notification> sendNotification(@RequestBody Notification notification) {
        return ResponseEntity.status(HttpStatus.CREATED).body(notificationService.sendNotification(notification));
    }

    // Send enrollment notification (convenience endpoint)
    @PostMapping("/enrollment")
    public ResponseEntity<Notification> sendEnrollmentNotification(@RequestBody Map<String, Object> request) {
        Long userId = Long.valueOf(request.get("userId").toString());
        String courseTitle = request.get("courseTitle").toString();
        return ResponseEntity.ok(notificationService.sendEnrollmentNotification(userId, courseTitle));
    }

    // Send grade notification (convenience endpoint)
    @PostMapping("/grade")
    public ResponseEntity<Notification> sendGradeNotification(@RequestBody Map<String, Object> request) {
        Long userId = Long.valueOf(request.get("userId").toString());
        String courseTitle = request.get("courseTitle").toString();
        String assignmentTitle = request.get("assignmentTitle").toString();
        Integer score = (Integer) request.get("score");
        return ResponseEntity.ok(notificationService.sendGradeNotification(userId, courseTitle, assignmentTitle, score));
    }

    // Send assignment notification (convenience endpoint)
    @PostMapping("/assignment")
    public ResponseEntity<Notification> sendAssignmentNotification(@RequestBody Map<String, Object> request) {
        Long userId = Long.valueOf(request.get("userId").toString());
        String assignmentTitle = request.get("assignmentTitle").toString();
        LocalDateTime dueDate = LocalDateTime.parse(request.get("dueDate").toString());
        return ResponseEntity.ok(notificationService.sendAssignmentNotification(userId, assignmentTitle, dueDate));
    }

    // Send quiz result notification (convenience endpoint)
    @PostMapping("/quiz-result")
    public ResponseEntity<Notification> sendQuizResultNotification(@RequestBody Map<String, Object> request) {
        Long userId = Long.valueOf(request.get("userId").toString());
        String quizTitle = request.get("quizTitle").toString();
        Integer score = (Integer) request.get("score");
        Integer totalPoints = (Integer) request.get("totalPoints");
        return ResponseEntity.ok(notificationService.sendQuizResultNotification(userId, quizTitle, score, totalPoints));
    }

    // Get all notifications for user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getUserNotifications(userId));
    }

    // Get unread notifications for user
    @GetMapping("/user/{userId}/unread")
    public ResponseEntity<List<Notification>> getUnreadNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getUnreadNotifications(userId));
    }

    // Get unread count for user
    @GetMapping("/user/{userId}/unread/count")
    public ResponseEntity<Map<String, Long>> getUnreadCount(@PathVariable Long userId) {
        Map<String, Long> response = new HashMap<>();
        response.put("count", notificationService.getUnreadCount(userId));
        return ResponseEntity.ok(response);
    }

    // Get notifications by type
    @GetMapping("/user/{userId}/type/{type}")
    public ResponseEntity<List<Notification>> getNotificationsByType(@PathVariable Long userId, @PathVariable String type) {
        return ResponseEntity.ok(notificationService.getNotificationsByType(userId, type));
    }

    // Get notification by ID
    @GetMapping("/{id}")
    public ResponseEntity<Notification> getNotificationById(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.getNotificationById(id));
    }

    // Mark notification as read
    @PutMapping("/{id}/read")
    public ResponseEntity<Notification> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }

    // Mark all notifications as read for user
    @PutMapping("/user/{userId}/read-all")
    public ResponseEntity<Void> markAllAsRead(@PathVariable Long userId) {
        notificationService.markAllAsRead(userId);
        return ResponseEntity.ok().build();
    }

    // Delete notification
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return ResponseEntity.noContent().build();
    }

    // Delete all notifications for user
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteAllUserNotifications(@PathVariable Long userId) {
        notificationService.deleteAllUserNotifications(userId);
        return ResponseEntity.noContent().build();
    }
}