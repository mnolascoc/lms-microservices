package com.tecsup.lms.enrollment.infrastructure.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value("${topics.enrollment-events}")
    private String enrollmentEventsTopic;

    @Bean
    public NewTopic enrollmentEventsTopic() {
        return TopicBuilder.name(enrollmentEventsTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
