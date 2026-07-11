package ma.enset.springangularjwspringsecurity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class SalaryAccountDTO extends BankAccountDTO {
    @NotBlank(message = "Employer is required")
    private String employer;

    @Positive(message = "Monthly salary must be positive")
    private BigDecimal monthlySalary;
}
