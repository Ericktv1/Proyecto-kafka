package co.vinni.kafka.SBProveedor.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class CatalogService {

    // Catálogo base
    private final Map<String, BigDecimal> prices = new LinkedHashMap<>() {{
        put("Pizza",      new BigDecimal("10000"));
        put("Hamburguesa",new BigDecimal("25000"));
        put("Perro Caliente", new BigDecimal("18000"));
        put("Gaseosa",    new BigDecimal("6000"));
        put("Papas",      new BigDecimal("2000"));
        put("Alitas",     new BigDecimal("20000"));
    }};

    public Map<String, BigDecimal> getPrices() {
        return prices;
    }
}
