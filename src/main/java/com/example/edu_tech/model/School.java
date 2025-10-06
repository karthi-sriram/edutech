package com.example.edu_tech.model;
import javax.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long schoolId;
    private String schoolName;
    @ManyToOne
    @JoinColumn(name = "districtId")
    private District district;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name="street",column = @Column(name = "street")),
            @AttributeOverride(name="city",column = @Column(name = "city")),
            @AttributeOverride(name="zipcode",column = @Column(name = "zipcode"))
    })
    Address address;



}
