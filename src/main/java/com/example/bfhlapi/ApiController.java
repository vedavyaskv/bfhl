package com.example.bfhlapi;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class ApiController {

    private final String USER_ID = "john_doe_17091999";
    private final String EMAIL = "john@xyz.com";
    private final String ROLL_NUMBER = "ABCD123";

    @PostMapping("/bfhl")
    public ResponseData processData(@RequestBody RequestData requestData) {
        ResponseData response = new ResponseData();

        List<String> data = requestData.getData();

        if (data == null) {
            response.setIs_success(false);
            return response;
        }

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        int sum = 0;

        List<Character> allAlphabetsForConcat = new ArrayList<>();

        for (String item : data) {
            if (item == null || item.isEmpty())
                continue;

            if (item.matches("-?\\d+")) {
                int value = Integer.parseInt(item);
                sum += value;
                if (value % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else {
                if (item.matches("[a-zA-Z]+")) {
                    alphabets.add(item.toUpperCase());
                    for (char c : item.toCharArray()) {
                        allAlphabetsForConcat.add(c);
                    }
                } else {
                    specialCharacters.add(item);
                }
            }
        }

        StringBuilder concatBuilder = new StringBuilder();
        boolean upper = true;
        for (int i = allAlphabetsForConcat.size() - 1; i >= 0; i--) {
            char c = allAlphabetsForConcat.get(i);
            concatBuilder.append(upper ? Character.toUpperCase(c) : Character.toLowerCase(c));
            upper = !upper;
        }

        response.setIs_success(true);
        response.setUser_id(USER_ID);
        response.setEmail(EMAIL);
        response.setRoll_number(ROLL_NUMBER);
        response.setEven_numbers(evenNumbers);
        response.setOdd_numbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcat_string(concatBuilder.toString());

        return response;
    }
}
