package org.example.standardtransactional.repository;

import java.util.Optional;
import org.example.standardtransactional.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {
}
