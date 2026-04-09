package com.devya.wallet.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

@Id
@GeneratedValue(strategy = GenerationType.UUID)
private UUID id;

}