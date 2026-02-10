package entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ledger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clientId;
    private Double amount;
    private String type;  // CREDIT or DEBIT
}