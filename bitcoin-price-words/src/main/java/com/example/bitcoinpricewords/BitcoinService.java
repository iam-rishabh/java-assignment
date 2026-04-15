package com.example.bitcoinpricewords;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class BitcoinService {

    private final RestTemplate restTemplate;

    public BitcoinService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getBitcoinPriceInINRWords() {
        try {
            String url = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur";

            Map<String, Map<String, Object>> response = restTemplate.getForObject(url, Map.class);

            // error handling 
            if (response == null || !response.containsKey("bitcoin")) {
                return "Error: Could not fetch Bitcoin price from API.";
            }

            // fetch inr int
            Map<String, Object> bitcoinData = response.get("bitcoin");
            Number inrNumber = (Number) bitcoinData.get("inr");
            long inrPrice = inrNumber.longValue();

            return NumberToWordsConverter.convertToIndianWords(inrPrice);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}