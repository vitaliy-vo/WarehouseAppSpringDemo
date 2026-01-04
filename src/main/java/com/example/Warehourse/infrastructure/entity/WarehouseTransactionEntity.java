package com.example.Warehourse.infrastructure.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Table(name="warehouse_transaction")
@Getter
@Setter
public class WarehouseTransactionEntity extends AbstractEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_transaction")
    private LocalDateTime dateTransaction;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "warehousesId")
    private WarehouseEntity warehousesId;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "blankId")
    private BlankEntity blankId;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "typeId")
    private TransactionTypeEntity typeId;

    @NotNull
    @Column(name = "quantity")
    private int quantity;
    @Column(name = "reference")
    private String reference;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "userId")
    private UserEntity userId;



}
