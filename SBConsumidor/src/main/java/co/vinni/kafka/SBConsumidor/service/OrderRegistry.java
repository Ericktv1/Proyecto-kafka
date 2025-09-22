package co.vinni.kafka.SBConsumidor.service;

import co.vinni.kafka.SBConsumidor.model.Order;
import co.vinni.kafka.SBConsumidor.model.OrderStatus;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderRegistry {
    private final Map<String, Order> orders = new ConcurrentHashMap<>();
    private final Map<String, OrderStatus> status = new ConcurrentHashMap<>();

    public void add(Order o) {
        orders.put(o.getId(), o);
        status.put(o.getId(), OrderStatus.PENDING);
    }

    public Optional<Order> get(String orderId) { return Optional.ofNullable(orders.get(orderId)); }
    public OrderStatus getStatus(String orderId) { return status.getOrDefault(orderId, null); }
    public Collection<Order> all() { return orders.values(); }

    public void setAccepted(String orderId) { status.put(orderId, OrderStatus.ACCEPTED); }
    public void setDenied(String orderId) { status.put(orderId, OrderStatus.DENIED); }
}
