package com.fare.fare_backend.controller;

import com.fare.fare_backend.model.FareHistory;
import com.fare.fare_backend.service.FareHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fares-history")
@CrossOrigin(origins = "*") // Allow frontend to call this
public class FareHistoryController {

    @Autowired
    private FareHistoryService fareHistoryService;

    @PostMapping("/save")
    public FareHistory saveFare(@RequestBody FareHistory fareHistory) {
        return fareHistoryService.saveFare(fareHistory);
    }

    @GetMapping("/all")
    public List<FareHistory> getAllFares() {
        return fareHistoryService.getAllFares();
    }
}
