package dev.aiko.app.api;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class ApiController {

    private final Counter counter;

    public ApiController(MeterRegistry meterRegistry) {
        this.counter = Counter.builder("hello_requests_total").description("Counter for api/v1/hello requests").register(meterRegistry);
    }


    @GetMapping("/hello")
    public Map<String, String> hello() {
        counter.increment();
        return Map.of("key", "value");
    }
}
