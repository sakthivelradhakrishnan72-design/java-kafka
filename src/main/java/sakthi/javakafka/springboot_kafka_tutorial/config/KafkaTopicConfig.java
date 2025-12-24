package sakthi.javakafka.springboot_kafka_tutorial.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic  javaKafkaTopic() {
        return TopicBuilder.name("java-kafka-topic").build();
    }
}
