package co.vinni.kafka.SBConsumidor.listener;

import co.vinni.kafka.SBConsumidor.model.Order;
import co.vinni.kafka.SBConsumidor.service.OrderRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerListener {
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumerListener.class);
    private final OrderRegistry registry;

    public KafkaConsumerListener(OrderRegistry registry) {
        this.registry = registry;
    }

    @KafkaListener(topics = "orders-topic", groupId = "orders-consumer-group",
            containerFactory = "kafkaListenerContainerFactory")
    public void onMessage(Order order) {
        log.info("Pedido recibido: {} / {} / {}", order.getId(), order.getCustomerName(), order.getTotal());
        registry.add(order); // queda en PENDING
    }
}
