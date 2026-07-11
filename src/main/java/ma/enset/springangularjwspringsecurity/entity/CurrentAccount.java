package ma.enset.springangularjwspringsecurity.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "current_accounts")
@Getter
@Setter
@NoArgsConstructor
public class CurrentAccount extends BankAccount {

    @PositiveOrZero(message = "Overdraft must be positive or zero")
    private BigDecimal overdraft;
}
