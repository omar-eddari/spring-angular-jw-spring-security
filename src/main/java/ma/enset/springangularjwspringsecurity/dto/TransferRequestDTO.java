package ma.enset.springangularjwspringsecurity.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TransferRequestDTO {
    @NotNull(message = "Source account id is required")
    private Long sourceAccountId;

    @NotNull(message = "Target account id is required")
    private Long targetAccountId;

    @Positive(message = "Transfer amount must be positive")
    private BigDecimal amount;
}
