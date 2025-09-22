package co.vinni.kafka.SBConsumidor.web;

import co.vinni.kafka.SBConsumidor.model.Invoice;
import co.vinni.kafka.SBConsumidor.model.Order;
import co.vinni.kafka.SBConsumidor.model.OrderStatus;
import co.vinni.kafka.SBConsumidor.service.InvoiceService;
import co.vinni.kafka.SBConsumidor.service.OrderRegistry;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderCommandController {
    private final OrderRegistry registry;
    private final InvoiceService invoices;

    public OrderCommandController(OrderRegistry registry, InvoiceService invoices) {
        this.registry = registry;
        this.invoices = invoices;
    }

    @GetMapping
    public Object all() { return registry.all(); }

    @GetMapping("/{orderId}/status")
    public Map<String,Object> status(@PathVariable String orderId) {
        var st = registry.getStatus(orderId);
        return Map.of("orderId", orderId, "status", st == null ? "UNKNOWN" : st.name());
    }

    @PostMapping("/{orderId}/accept")
    public Map<String,Object> accept(@PathVariable String orderId) {
        var order = registry.get(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        registry.setAccepted(orderId);
        Invoice inv = invoices.generateFrom(order); // generar factura aquí
        return Map.of("status", "ACCEPTED", "invoiceId", inv.getId());
    }

    @GetMapping("/pending")
    public Collection<Order> pending() {
        return registry.all().stream()
                .filter(o -> OrderStatus.PENDING.equals(registry.getStatus(o.getId())))
                .toList();
    }


    @PostMapping("/{orderId}/deny")
    public Map<String,Object> deny(@PathVariable String orderId) {
        if (registry.get(orderId).isEmpty()) throw new RuntimeException("Order not found");
        registry.setDenied(orderId);
        return Map.of("status", "DENIED");
    }

}
