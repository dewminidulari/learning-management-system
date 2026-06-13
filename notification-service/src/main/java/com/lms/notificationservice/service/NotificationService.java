package com.lms.notificationservice.service;



import com.lms.notificationservice.entity.Notification;
import com.lms.notificationservice.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    // Send notification
    public Notification sendNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    // Send enrollment notification
    public Notification sendEnrollmentNotification(Long userId, String courseTitle) {
        Notification notification = new Notification(
                userId,
                "ENROLLMENT",
                "Course Enrollment Successful",
                "You have successfully enrolled in " + courseTitle,
                "IN_APP"
        );
        return notificationRepository.save(notification);
    }

    // Send grade notification
    public Notification sendGradeNotification(Long userId, String courseTitle, String assignmentTitle, Integer score) {
        Notification notification = new Notification(
                userId,
                "GRADE",
                "Grade Posted",
                "Your grade for '" + assignmentTitle + "' in " + courseTitle + " is " + score + "/100",
                "EMAIL"
        );
        return notificationRepository.save(notification);
    }

    // Send assignment notification
    public Notification sendAssignmentNotification(Long userId, String assignmentTitle, LocalDateTime dueDate) {
        Notification notification = new Notification(
                userId,
                "ASSIGNMENT",
                "Assignment Deadline Approaching",
                "Assignment '" + assignmentTitle + "' is due on " + dueDate,
                "PUSH"
        );
        return notificationRepository.save(notification);
    }

    // Send announcement
    public Notification sendAnnouncement(Long userId, String courseTitle, String announcement) {
        Notification notification = new Notification(
                userId,
                "ANNOUNCEMENT",
                "New Announcement in " + courseTitle,
                announcement,
                "IN_APP"
        );
        return notificationRepository.save(notification);
    }

    // Send quiz result notification
    public Notification sendQuizResultNotification(Long userId, String quizTitle, Integer score, Integer totalPoints) {
        Notification notification = new Notification(
                userId,
                "QUIZ",
                "Quiz Result Available",
                "Your score for '" + quizTitle + "' is " + score + "/" + totalPoints,
                "IN_APP"
        );
        return notificationRepository.save(notification);
    }

    // Get all notifications for user
    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    // Get unread notifications for user
    public List<Notification> getUnreadNotifications(Long userId) {
        return notificationRepository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId);
    }

    // Get unread count
    public long getUnreadCount(Long userId) {
        return notificationRepository.countByUserIdAndIsReadFalse(userId);
    }

    // Get notifications by type
    public List<Notification> getNotificationsByType(Long userId, String type) {
        return notificationRepository.findByUserIdAndTypeOrderByCreatedAtDesc(userId, type);
    }

    // Get notification by ID
    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
    }

    // Mark as read
    public Notification markAsRead(Long id) {
        notificationRepository.markAsRead(id);
        return getNotificationById(id);
    }

    // Mark all as read for user
    public void markAllAsRead(Long userId) {
        notificationRepository.markAllAsReadByUser(userId);
    }

    // Delete notification
    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }

    // Delete all notifications for user
    public void deleteAllUserNotifications(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
        notificationRepository.deleteAll(notifications);
    }

    // Broadcast to all users (simplified - would call user service in real scenario)
    public void broadcastToAll(String title, String message, List<Long> userIds) {
        for (Long userId : userIds) {
            Notification notification = new Notification(userId, "ANNOUNCEMENT", title, message, "EMAIL");
            notificationRepository.save(notification);
        }
    }
}
