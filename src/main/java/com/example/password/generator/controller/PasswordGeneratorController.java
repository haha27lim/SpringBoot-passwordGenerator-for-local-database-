package com.example.password.generator.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.example.password.generator.model.Password;
import com.example.password.generator.services.PasswordGeneratorService;

@Controller
public class PasswordGeneratorController {

    @Autowired
    private PasswordGeneratorService passwordGeneratorService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping(path = { "/", "/index.html" })
    public String home() {
        return "home";
    }

    @PostMapping(path="/generate")
    public String generatePassword(@RequestParam int length, @RequestParam(required = false) boolean includeNumbers,
                                @RequestParam(required = false) boolean includeUppercase,
                                @RequestParam(required = false) boolean includeLowercase,
                                @RequestParam(required = false) boolean includeSymbols,
                                @RequestParam String websiteName, Model model) {

        String password = passwordGeneratorService.generatePassword(length, includeNumbers, includeUppercase, includeLowercase, includeSymbols);
        Date date = new Date(); // current date and time
        jdbcTemplate.update("INSERT INTO data (website_name, password, generated_date) VALUES (?, ?, ?)", websiteName, password, date);
                                
        Password passwordObj = new Password();
        passwordObj.setWebsiteName(websiteName);
        passwordObj.setPassword(password);
                                
        model.addAttribute("password", passwordObj);
                                
        return "result";                      

    }
}
