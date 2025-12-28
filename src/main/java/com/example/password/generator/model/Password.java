package com.example.password.generator.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Password {
    
    private int id;
    private String websiteName;
    private String password;
    private LocalDateTime generatedDate;

}
