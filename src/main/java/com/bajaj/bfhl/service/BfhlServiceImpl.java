package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequestDto;
import com.bajaj.bfhl.dto.BfhlResponseDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "abhay_dugaya_01052004";
    private static final String EMAIL = "abhaydugaya230499@acropolis.in";
    private static final String ROLL_NUMBER = "0827CI231003";

    @Override
    public BfhlResponseDto processData(BfhlRequestDto requestDto) {
        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        int sumOfNumbers = 0;
        List<String> rawAlphabetsList = new ArrayList<>();

        if (requestDto != null && requestDto.getData() != null) {
            for (String element : requestDto.getData()) {
                if (element == null) continue;

                if (isInteger(element)) {
                    int val = Integer.parseInt(element);
                    sumOfNumbers += val;
                    if (val % 2 == 0) {
                        evenNumbers.add(element);
                    } else {
                        oddNumbers.add(element);
                    }
                } else if (isAlphabetic(element)) {
                    alphabets.add(element.toUpperCase());
                    rawAlphabetsList.add(element);
                } else {
                    specialCharacters.add(element);
                }
            }
        }

        // Generate reversed alternating caps of all alphabetical characters
        String reversedAlternatingCaps = generateReversedAlternatingCaps(rawAlphabetsList);

        return new BfhlResponseDto(
                true,
                USER_ID,
                EMAIL,
                ROLL_NUMBER,
                evenNumbers,
                oddNumbers,
                alphabets,
                specialCharacters,
                sumOfNumbers,
                reversedAlternatingCaps
        );
    }

    private boolean isInteger(String s) {
        if (s == null || s.trim().isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(s.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlphabetic(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        return s.matches("^[a-zA-Z]+$");
    }

    private String generateReversedAlternatingCaps(List<String> rawAlphabets) {
        if (rawAlphabets == null || rawAlphabets.isEmpty()) {
            return "";
        }

        // Concatenate alphabetical strings in reverse order
        List<String> reversedList = new ArrayList<>(rawAlphabets);
        Collections.reverse(reversedList);
        StringBuilder concatBuilder = new StringBuilder();
        for (String word : reversedList) {
            concatBuilder.append(word);
        }

        String concatenated = concatBuilder.toString();
        StringBuilder alternatingBuilder = new StringBuilder();

        // Convert the concatenated string to alternating caps
        // Index 0: Upper, Index 1: Lower, Index 2: Upper, etc.
        for (int i = 0; i < concatenated.length(); i++) {
            char c = concatenated.charAt(i);
            if (i % 2 == 0) {
                alternatingBuilder.append(Character.toUpperCase(c));
            } else {
                alternatingBuilder.append(Character.toLowerCase(c));
            }
        }

        return alternatingBuilder.toString();
    }
}
