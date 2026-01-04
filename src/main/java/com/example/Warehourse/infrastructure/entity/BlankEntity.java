package com.example.Warehourse.infrastructure.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "blanks")
public class BlankEntity extends AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,name = "name_value")
    private String nameValue;

    @Column(name = "path_foto")
    private String photo;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "warehous_id")
    private WarehouseEntity warehousesId;

    @NotNull
    @Column(name = "isactive")
    private boolean isActive;
}
