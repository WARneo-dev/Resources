package com.coding.accounts.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter@Setter@ToString@AllArgsConstructor@NoArgsConstructor
public class Accounts extends BaseEntity {

    @Id
    private Long accountNo;

    private Long customerId;

    private String accountType;

    private String branchAddress;

}
