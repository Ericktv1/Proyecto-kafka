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

}
