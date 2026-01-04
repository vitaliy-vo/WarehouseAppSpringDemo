package com.example.Warehourse.infrastructure.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Table(name = "user_role")
@Getter
@Setter
@Entity
public class RoleEntity extends AbstractEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name_role")
    private String nameRole;

    @Column(name = "description")
    private String description;
    
    @NotNull
    @Column(name = "is_active")
    private boolean isActive;

}
