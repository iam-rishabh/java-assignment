package com.example.bitcoinpricewords;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BitcoinPriceWordsApplication implements CommandLineRunner {

    private final BitcoinService bitcoinService;

    public BitcoinPriceWordsApplication(BitcoinService bitcoinService) {
        this.bitcoinService = bitcoinService;
    }

    public static void main(String[] args) {
        SpringApplication.run(BitcoinPriceWordsApplication.class, args);
    }

    // override for custom instructions menu 
    @Override
    public void run(String... args) throws Exception {
        String priceInWords = bitcoinService.getBitcoinPriceInINRWords();
        System.out.println("\n***************************************");
        System.out.println("Bitcoin Price in INR (in words):");
        System.out.println(priceInWords);
        System.out.println("*****************************************\n");
    }

}