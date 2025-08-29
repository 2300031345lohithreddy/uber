package com.fare.fare_backend.controller;

import com.fare.fare_backend.service.RedirectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redirect")
@CrossOrigin(origins = "*")
public class RedirectController {

    @Autowired
    private RedirectService redirectService;

    @GetMapping
    public String[] getRedirectLinks(@RequestParam String pickup, @RequestParam String drop) {
        return redirectService.generateRedirectUrls(pickup, drop);
    }
}
