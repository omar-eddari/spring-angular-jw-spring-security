package ma.enset.springangularjwspringsecurity.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import ma.enset.springangularjwspringsecurity.enums.OperationType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class AccountOperationDTO {
    private Long id;
    private LocalDateTime operationDate;

    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotNull(message = "Operation type is required")
    private OperationType type;

    private String description;
    private Long bankAccountId;
}
