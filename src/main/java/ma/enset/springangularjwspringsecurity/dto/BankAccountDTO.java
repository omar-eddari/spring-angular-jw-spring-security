package ma.enset.springangularjwspringsecurity.dto;

import lombok.Getter;
import lombok.Setter;
import ma.enset.springangularjwspringsecurity.enums.AccountStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class BankAccountDTO {
    private Long id;
    private BigDecimal balance;
    private LocalDateTime createdAt;
    private AccountStatus status;
    private String type;
    private Long customerId;
}
