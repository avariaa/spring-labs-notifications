package com.example.spring_lab3_notifications.repository;

import com.example.spring_lab3_notifications.model.entity.Notification;
import com.example.spring_lab3_notifications.model.enums.NotificationChannel;
import com.example.spring_lab3_notifications.model.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByStatus(NotificationStatus status);

    List<Notification> findByChannel(NotificationChannel channel);

    List<Notification> findByRecipientId(Long recipientId);

    List<Notification> findByStatusAndChannel(
            NotificationStatus status,
            NotificationChannel channel
    );

    List<Notification> findByStatusOrderByCreatedAtDesc(
            NotificationStatus status
    );

    @Query("""
            select n
            from Notification n
            where n.recipient.id = :recipientId
              and n.status = :status
            """)
    List<Notification> findByRecipientIdAndStatusCustom(
            @Param("recipientId") Long recipientId,
            @Param("status") NotificationStatus status
    );

    @Query(value = """
            select *
            from notifications
            where recipient_id = :recipientId
              and status = :status
            """, nativeQuery = true)
    List<Notification> findNativeByRecipientIdAndStatus(
            @Param("recipientId") Long recipientId,
            @Param("status") String status
    );
}