package com.example.userservice.consumer;

import com.example.userservice.entities.ProcessedEvent;
import com.example.userservice.entities.UserInfoDto;
import com.example.userservice.repository.ProcessedEventRepository;
import com.example.userservice.services.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceConsumer {

    @Autowired
    private UserService userService;

    @Autowired
    private ProcessedEventRepository processedEventRepository;

    @Autowired
    private ObjectMapper objectMapper;

    //@Transactional
    @KafkaListener(topics = "user_service", groupId = "userinfo-consumer-group")
    public void listen(UserInfoDto eventData) {
        System.out.println("📩 Received: " + eventData);
        try {
                String eventId = eventData.getEventId();
                String userId = eventData.getUserId();
                if (eventId == null || processedEventRepository.existsById(eventId)) {
                    // Already processed, skip
                    System.out.println("⚠️ Skipping duplicate or null event: " + eventId);
                    return;
                }
                userService.createOrUpdateUser(eventData);
                processedEventRepository.save(new ProcessedEvent(eventId, userId));
                System.out.println("✅ Event processed: " + eventId);
        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("AuthServiceConsumer: Exception is thrown while consuming kafka event");
        }
    }


}
