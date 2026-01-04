package com.example.Warehourse.infrastructure.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name ="warehous" )
@Getter
@Setter
public class WarehouseEntity extends  AbstractEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @NotNull
    @Column(name = "is_active")
    private boolean isActive;

    @OneToMany(mappedBy = "warehousesId")
    private List<BlankEntity> blankEntities = new ArrayList<>();
}
