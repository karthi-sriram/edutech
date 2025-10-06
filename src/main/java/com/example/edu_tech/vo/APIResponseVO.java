package com.example.edu_tech.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class APIResponseVO{

    private Integer statusCode;
    private String response;
    private LocalDateTime localDateTime;


}
