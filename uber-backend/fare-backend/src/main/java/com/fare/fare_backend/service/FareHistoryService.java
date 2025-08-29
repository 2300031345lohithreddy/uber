package com.fare.fare_backend.service;

import com.fare.fare_backend.model.FareHistory;
import com.fare.fare_backend.repository.FareHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FareHistoryService {

    @Autowired
    private FareHistoryRepository fareHistoryRepository;

    public FareHistory saveFare(FareHistory fareHistory) {
        return fareHistoryRepository.save(fareHistory);
    }

    public List<FareHistory> getAllFares() {
        return fareHistoryRepository.findAll();
    }
}
