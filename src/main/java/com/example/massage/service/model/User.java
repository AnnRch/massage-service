package com.example.massage.service.model;

import com.example.massage.service.model.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import lombok.experimental.SuperBuilder;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "USERS")
@Inheritance(strategy = InheritanceType.JOINED)
//@SuperBuilder(toBuilder = true)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

//    @NotBlank(message = "Name is required")
    private String name;

//    @NotBlank(message = "Email is required")
    private String email;

//    @Pattern(
//            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\\\d)(?=.*[\\\\W_]).{8,}$",
//            message = "Password must be at least 8 characters and include uppercase, lowercase, number and special characters"
//    )
    private String password;

//    @Pattern(
//            regexp = "^\\\\+?\\\\d{10,15}$",
//            message = "WhatsApp number must be 10–15 digits and can start with a +"
//    )
    private String phone;

//    @Pattern(
//            regexp = "[F|M]",
//            message = "Gender must be Male/Female only (M/F)"
//    )
    private Character gender;

    @Enumerated(EnumType.STRING)
    private Role role;

    public User(){}
//
    public User(Long id, String name, String email, String password, String phone, Character gender, Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.gender = gender;
        this.role = role;
    }
}
