package org.example.standardtransactional.repository;

import org.example.standardtransactional.entity.OrderRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRecordRepository extends JpaRepository<OrderRecord, Long> {


}
