package org.example.standardtransactional.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {

    private final StockService stockService;
    private final PaymentService paymentService;
    private final OrderRecordService orderRecordService;

    @Transactional
    public void processOrder() {
        try {
            // 1. 재고 감소
            stockService.save();
            // 2. 결제 처리
            paymentService.save();
            // 3. 주문 기록 s
            orderRecordService.save();
        } catch ( Exception e ) {
            log.info("결제 도중 에러 발생");
            throw e;
        }
    }
}
