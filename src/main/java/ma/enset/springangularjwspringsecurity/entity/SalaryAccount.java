package ma.enset.springangularjwspringsecurity.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "salary_accounts")
@Getter
@Setter
@NoArgsConstructor
public class SalaryAccount extends BankAccount {

    @NotBlank(message = "Employer is required")
    private String employer;

    @Positive(message = "Monthly salary must be positive")
    private BigDecimal monthlySalary;
}
