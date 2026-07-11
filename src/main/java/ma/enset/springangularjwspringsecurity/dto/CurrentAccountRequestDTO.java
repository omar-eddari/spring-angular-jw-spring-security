package ma.enset.springangularjwspringsecurity.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CurrentAccountRequestDTO {
    @NotNull(message = "Customer id is required")
    private Long customerId;

    @PositiveOrZero(message = "Initial balance must be positive or zero")
    private BigDecimal initialBalance;

    @PositiveOrZero(message = "Overdraft must be positive or zero")
    private BigDecimal overdraft;
}
