package com.example.bitcoinpricewords;

import com.ibm.icu.text.RuleBasedNumberFormat;
import java.util.Locale;

public class NumberToWordsConverter {
    
    // function to capitalize first letter
    private static String capitalizeWords(String input) {
        if (input == null || input.isEmpty()) return input;
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
                      .append(" "); 
            }
        }
        return result.toString().trim();
    }

    public static String convertToIndianWords(long number) {
        if (number == 0) {
            return "Zero";
        }

        // custom rules for indian
        String rules = 
            "%spellout-numbering:\n" +
            "-x: minus >>;\n" +
            "x.x: << point >>;\n" +
            "0: zero;\n" +
            "1: one; 2: two; 3: three; 4: four; 5: five; 6: six; 7: seven; 8: eight; 9: nine;\n" +
            "10: ten; 11: eleven; 12: twelve; 13: thirteen; 14: fourteen; 15: fifteen;\n" +
            "16: sixteen; 17: seventeen; 18: eighteen; 19: nineteen;\n" +
            "20: twenty[ >>]; 30: thirty[ >>]; 40: forty[ >>]; 50: fifty[ >>];\n" +
            "60: sixty[ >>]; 70: seventy[ >>]; 80: eighty[ >>]; 90: ninety[ >>];\n" +
            "100: << hundred[ >>];\n" +
            "1000: << thousand[ >>];\n" +
            "100000: << lakh[ >>];\n" +
            "10000000: << crore[ >>];\n" +
            "1000000000: << billion[ >>];";   // for very large numbers

        try {
            RuleBasedNumberFormat formatter = new RuleBasedNumberFormat(rules, Locale.US);
            String words = formatter.format(number);

            return capitalizeWords(words);
        } catch (Exception e) {
            e.printStackTrace();
            return "Error converting number to words";
        }
    }

}