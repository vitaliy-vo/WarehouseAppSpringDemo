package com.example.Warehourse.dal.repository.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_data",indexes = {
@Index(name = "idx_login", columnList = "login")
})
@Getter
@Setter
public class UserEntity extends AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @Size(min = 3, max = 50)
    private String login;

    @Column(name = "hash_password")
    private byte[] hashPassword;
    @Column(name = "salt")
    private byte[] salt;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    @Column(name = "is_active")
    private boolean active = true;

}
