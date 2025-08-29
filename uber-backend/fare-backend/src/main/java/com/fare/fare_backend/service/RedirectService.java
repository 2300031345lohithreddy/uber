package com.fare.fare_backend.service;

import org.springframework.stereotype.Service;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class RedirectService {

    public String generateRedirectUrl(String provider, String pickup, String drop) {
        switch (provider.toLowerCase()) {
            case "uber":
                return "https://m.uber.com/ul/?action=setPickup&pickup=" + pickup + "&dropoff=" + drop;
            case "ola":
                return "https://olawebcdn.com/?pickup=" + pickup + "&drop=" + drop;
            case "rapido":
                return "https://rapido.bike/?pickup=" + pickup + "&drop=" + drop;
            default:
                return "https://example.com";
        }
    }

    public String[] generateRedirectUrls(String pickup, String drop) {
        String encodedPickup = URLEncoder.encode(pickup, StandardCharsets.UTF_8);
        String encodedDrop   = URLEncoder.encode(drop,   StandardCharsets.UTF_8);
        return new String[]{
                generateRedirectUrl("uber", encodedPickup, encodedDrop),
                generateRedirectUrl("ola", encodedPickup, encodedDrop),
                generateRedirectUrl("rapido", encodedPickup, encodedDrop)
        };
    }
}
