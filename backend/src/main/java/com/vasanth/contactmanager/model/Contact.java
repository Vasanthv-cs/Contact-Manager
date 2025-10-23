package com.vasanth.contactmanager.model;

import jakarta.persistence.*;
import org.springframework.data.domain.*;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Entity  // tells Hibernate this class represents a table in MySQL
@Data    // automatically generates getters/setters, toString, etc.
@NoArgsConstructor // generates an empty constructor
@AllArgsConstructor // generates a constructor with all fields
public class Contact {

    @Id  // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$",message = "phone must be 10 digits")
    private String phone;

}

