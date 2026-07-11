package ma.enset.springangularjwspringsecurity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class SalaryAccountRequestDTO {
    @NotNull(message = "Customer id is required")
    private Long customerId;

    @PositiveOrZero(message = "Initial balance must be positive or zero")
    private BigDecimal initialBalance;

    @NotBlank(message = "Employer is required")
    private String employer;

    @Positive(message = "Monthly salary must be positive")
    private BigDecimal monthlySalary;
}
