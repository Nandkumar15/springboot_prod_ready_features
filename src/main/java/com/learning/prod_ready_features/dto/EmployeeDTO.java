package com.learning.prod_ready_features.dto;



import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;


import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class EmployeeDTO {

    private long id;


    private String firstName;

   private String lastName;

    private String email;

   private String phoneNumber;


    private Integer age;

    private String role;

     private String designation;

    private Double salary;

   private LocalDate dateOfJoining;

    @JsonProperty("isActive")
   private boolean isActive;
}
