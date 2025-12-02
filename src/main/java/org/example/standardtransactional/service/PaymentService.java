package org.example.standardtransactional.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.standardtransactional.entity.Payment;
import org.example.standardtransactional.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    @Transactional
    public void save() {
        paymentRepository.save(new Payment(1L,"GOOD"));
        log.info("결제 처리 저장 완료");
    }
}
