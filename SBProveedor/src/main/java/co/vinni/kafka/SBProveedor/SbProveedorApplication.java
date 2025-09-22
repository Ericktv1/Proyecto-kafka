package co.vinni.kafka.SBProveedor;

import co.vinni.kafka.SBProveedor.model.Order;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class SbProveedorApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbProveedorApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(KafkaTemplate<String, Order> kafkaTemplate) {
		return args -> {
			// Mensaje de prueba al arrancar
			Order o = new Order("Juan Pérez", List.of("Pizza Pepperoni", "Gaseosa"), new BigDecimal("45000"));
			kafkaTemplate.send("orders-topic", o.getId(), o);
		};
	}
}
