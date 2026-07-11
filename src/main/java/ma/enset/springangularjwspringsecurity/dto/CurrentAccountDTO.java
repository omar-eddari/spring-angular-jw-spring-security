package ma.enset.springangularjwspringsecurity.dto;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CurrentAccountDTO extends BankAccountDTO {
    @PositiveOrZero(message = "Overdraft must be positive or zero")
    private BigDecimal overdraft;
}
