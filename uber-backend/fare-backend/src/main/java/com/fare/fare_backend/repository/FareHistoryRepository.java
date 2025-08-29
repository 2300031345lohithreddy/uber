package com.fare.fare_backend.repository;

import com.fare.fare_backend.model.FareHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FareHistoryRepository extends JpaRepository<FareHistory, Long> {
    // You can define custom query methods here later if needed
}
