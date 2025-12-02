package org.example.standardtransactional.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.standardtransactional.entity.Stock;
import org.example.standardtransactional.repository.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class StockService {

    private final StockRepository stockRepository;


    @Transactional
    public void save() {
        stockRepository.save(new Stock(1L,1));
        log.info("재고 감소 저장완료");
    }

}