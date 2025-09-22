package co.vinni.kafka.SBConsumidor.service;

import co.vinni.kafka.SBConsumidor.model.Invoice;
import co.vinni.kafka.SBConsumidor.model.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InvoiceService {

    // “persistencia” en memoria para la demo
    private final Map<String, Invoice> invoices = new ConcurrentHashMap<>();

    // Impuesto: 19% (ajústalo si quieres)
    private static final BigDecimal TAX_RATE = new BigDecimal("0.19");

    public Invoice generateFrom(Order order) {
        // Si el total es con IVA incluido, calculamos subtotal y tax reversando el IVA
        BigDecimal total = order.getTotal() == null ? BigDecimal.ZERO : order.getTotal();
        BigDecimal divisor = BigDecimal.ONE.add(TAX_RATE);         // 1.19
        BigDecimal subtotal = total.divide(divisor, 2, RoundingMode.HALF_UP);
        BigDecimal tax = total.subtract(subtotal).setScale(2, RoundingMode.HALF_UP);

        Invoice invoice = new Invoice(
                order.getId(),
                order.getCustomerName(),
                order.getItems(),
                subtotal,
                tax,
                total.setScale(2, RoundingMode.HALF_UP)
        );
        invoices.put(invoice.getId(), invoice);
        return invoice;
    }

    public Collection<Invoice> findAll() {
        return invoices.values();
    }

    public Optional<Invoice> findById(String id) {
        return Optional.ofNullable(invoices.get(id));
    }
}
