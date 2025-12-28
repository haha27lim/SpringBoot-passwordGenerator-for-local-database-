package com.example.password.generator.services;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;


@Service
public class PasswordGeneratorService {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String NUMBERS = "0123456789";
    private static final String UPPERCASE_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE_CHARACTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String SYMBOLS = "!·$%&/()=";
    
    public String generatePassword(int length, boolean includeNumbers, boolean includeUppercase, boolean includeLowercase, boolean includeSymbols) {

        String password = "";
        Random random = new SecureRandom();
    
        // Create a list of character sets based on user input
        ArrayList<String> charSets = new ArrayList<>();
        if (includeNumbers) {
            charSets.add(NUMBERS);
        }
        if (includeUppercase) {
            charSets.add(UPPERCASE_CHARACTERS);
        }
        if (includeLowercase) {
            charSets.add(LOWERCASE_CHARACTERS);
        }
        if (includeSymbols) {
            charSets.add(SYMBOLS);
        }
    
        boolean passwordExists = true;
        while (passwordExists) {
            // Make sure at least one character from each selected character set is included in the password
            password = "";
            for (String charSet : charSets) {
                password += charSet.charAt(random.nextInt(charSet.length()));
            }
    
            // Fill the remaining length of the password with random characters from all selected character sets
            for (int i = charSets.size(); i < length; i++) {
                String charSet = charSets.get(random.nextInt(charSets.size()));
                password += charSet.charAt(random.nextInt(charSet.length()));
            }
    
            // Shuffle the password to make it more random
            char[] passwordArray = password.toCharArray();
            for (int i = passwordArray.length - 1; i > 0; i--) {
                int index = random.nextInt(i + 1);
                char temp = passwordArray[index];
                passwordArray[index] = passwordArray[i];
                passwordArray[i] = temp;
            }
            password = new String(passwordArray);
    
            // Check if the password already exists in the database
            String sql = "SELECT COUNT(*) FROM data WHERE password = ?";
            int count = jdbcTemplate.queryForObject(sql, Integer.class, password);
            if (count == 0) {
                break;
            }
        }
    
        return password;
    }

    
}
