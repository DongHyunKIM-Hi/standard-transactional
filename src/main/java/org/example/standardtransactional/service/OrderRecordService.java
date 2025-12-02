package org.example.standardtransactional.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.standardtransactional.entity.OrderRecord;
import org.example.standardtransactional.repository.OrderRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderRecordService {

    private final OrderRecordRepository orderRecordRepository;

    @Transactional
    public void save() {
        orderRecordRepository.save(new OrderRecord(1L,"Good"));
        log.info("주문기록 저장 완료");
    }
}
