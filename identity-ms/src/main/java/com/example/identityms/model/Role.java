package com.example.identityms.model;

import com.example.identityms.model.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;


@Entity(name = "role")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private UserRole name;
    private String description;
}
