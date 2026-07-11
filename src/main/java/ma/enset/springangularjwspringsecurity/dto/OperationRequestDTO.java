package ma.enset.springangularjwspringsecurity.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import ma.enset.springangularjwspringsecurity.enums.OperationType;

import java.math.BigDecimal;

@Getter
@Setter
public class OperationRequestDTO {
    @NotNull(message = "Account id is required")
    private Long accountId;

    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotNull(message = "Operation type is required")
    private OperationType type;

    private String description;
}
