package com.bajaj.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class BfhlResponseDto {
    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("email")
    private String email;

    @JsonProperty("roll_number")
    private String rollNumber;

    @JsonProperty("even_numbers")
    private List<String> evenNumbers;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;

    @JsonProperty("alphabets")
    private List<String> alphabets;

    @JsonProperty("special_characters")
    private List<String> specialCharacters;

    @JsonProperty("sum_of_numbers")
    private int sumOfNumbers;

    @JsonProperty("reversed_alternating_caps_alphabets")
    private String reversedAlternatingCapsAlphabets;

    public BfhlResponseDto() {
    }

    public BfhlResponseDto(boolean isSuccess, String userId, String email, String rollNumber,
                           List<String> evenNumbers, List<String> oddNumbers, List<String> alphabets,
                           List<String> specialCharacters, int sumOfNumbers, String reversedAlternatingCapsAlphabets) {
        this.isSuccess = isSuccess;
        this.userId = userId;
        this.email = email;
        this.rollNumber = rollNumber;
        this.evenNumbers = evenNumbers;
        this.oddNumbers = oddNumbers;
        this.alphabets = alphabets;
        this.specialCharacters = specialCharacters;
        this.sumOfNumbers = sumOfNumbers;
        this.reversedAlternatingCapsAlphabets = reversedAlternatingCapsAlphabets;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean success) {
        isSuccess = success;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public List<String> getEvenNumbers() {
        return evenNumbers;
    }

    public void setEvenNumbers(List<String> evenNumbers) {
        this.evenNumbers = evenNumbers;
    }

    public List<String> getOddNumbers() {
        return oddNumbers;
    }

    public void setOddNumbers(List<String> oddNumbers) {
        this.oddNumbers = oddNumbers;
    }

    public List<String> getAlphabets() {
        return alphabets;
    }

    public void setAlphabets(List<String> alphabets) {
        this.alphabets = alphabets;
    }

    public List<String> getSpecialCharacters() {
        return specialCharacters;
    }

    public void setSpecialCharacters(List<String> specialCharacters) {
        this.specialCharacters = specialCharacters;
    }

    public int getSumOfNumbers() {
        return sumOfNumbers;
    }

    public void setSumOfNumbers(int sumOfNumbers) {
        this.sumOfNumbers = sumOfNumbers;
    }

    public String getReversedAlternatingCapsAlphabets() {
        return reversedAlternatingCapsAlphabets;
    }

    public void setReversedAlternatingCapsAlphabets(String reversedAlternatingCapsAlphabets) {
        this.reversedAlternatingCapsAlphabets = reversedAlternatingCapsAlphabets;
    }
}
