package com.example.edu_tech.model;
import lombok.*;

import javax.persistence.Embeddable;
import javax.persistence.Embedded;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class Address {
    private String doorNo;
    private String address_line;
    private String city;
    private String zipcode;
}
