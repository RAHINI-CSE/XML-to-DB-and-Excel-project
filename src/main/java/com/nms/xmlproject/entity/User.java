package com.nms.xmlproject.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private long id;

    private String name;
    private String email;
}