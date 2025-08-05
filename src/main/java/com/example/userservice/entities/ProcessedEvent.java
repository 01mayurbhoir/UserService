package com.example.userservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.Instant;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProcessedEvent {
    @Id
    private String eventId;
    private String userId;
    private Instant processedAt;

    public ProcessedEvent(String eventId, String userId) {
        this.eventId = eventId;
        this.userId = userId;
        this.processedAt = Instant.now();
    }
}