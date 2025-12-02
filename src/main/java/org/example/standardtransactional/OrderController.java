package org.example.standardtransactional;

import java.io.IOException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.standardtransactional.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public void order() throws IOException {
        orderService.processOrder();
    }
}
