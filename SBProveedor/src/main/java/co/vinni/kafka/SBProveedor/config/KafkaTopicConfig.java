package co.vinni.kafka.SBProveedor.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic ordersTopic() {
        Map<String, String> cfg = new HashMap<>();
        cfg.put(TopicConfig.CLEANUP_POLICY_CONFIG, TopicConfig.CLEANUP_POLICY_DELETE);
        cfg.put(TopicConfig.RETENTION_MS_CONFIG, "86400000");
        cfg.put(TopicConfig.SEGMENT_BYTES_CONFIG, "1073741824");
        cfg.put(TopicConfig.MAX_MESSAGE_BYTES_CONFIG, "1000012");

        return TopicBuilder.name("orders-topic")
                .partitions(2)
                .replicas(1)
                .configs(cfg)
                .build();
    }
}
