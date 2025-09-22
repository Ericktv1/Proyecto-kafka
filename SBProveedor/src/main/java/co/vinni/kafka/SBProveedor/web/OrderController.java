package co.vinni.kafka.SBProveedor.web;

import co.vinni.kafka.SBProveedor.model.Order;
import co.vinni.kafka.SBProveedor.service.CatalogService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
@CrossOrigin // permite llamadas desde 8069 si hicieras pruebas cruzadas
public class OrderController {

    private final KafkaTemplate<String, Order> kafkaTemplate;
    private final CatalogService catalog;

    public OrderController(KafkaTemplate<String, Order> kafkaTemplate, CatalogService catalog) {
        this.kafkaTemplate = kafkaTemplate;
        this.catalog = catalog;
    }

    // 👉 Catálogo para la UI
    @GetMapping("/catalog")
    public Map<String, java.math.BigDecimal> catalog() {
        return catalog.getPrices();
    }

    // Crea el pedido: recalcula total de forma segura según catálogo
    @PostMapping
    public Map<String, String> create(@RequestBody Order order) {
        BigDecimal total = BigDecimal.ZERO;
        if (order.getItems() != null) {
            for (String item : order.getItems()) {
                var price = catalog.getPrices().get(item);
                if (price != null) total = total.add(price);
            }
        }
        // reconstruimos el Order para setear id/fecha y total correcto
        order = new Order(order.getCustomerName(), order.getItems(), total);
        kafkaTemplate.send("orders-topic", order.getId(), order);
        return Map.of("status", "OK", "orderId", order.getId());
    }
}
