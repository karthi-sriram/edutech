package com.example.edu_tech.vo;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AddressVO {

    private String doorNo;
    private String address_line;
    private String city;
    private String zipcode;


}
