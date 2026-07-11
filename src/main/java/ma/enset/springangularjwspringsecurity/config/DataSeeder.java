package ma.enset.springangularjwspringsecurity.config;

import lombok.RequiredArgsConstructor;
import ma.enset.springangularjwspringsecurity.entity.CurrentAccount;
import ma.enset.springangularjwspringsecurity.entity.Customer;
import ma.enset.springangularjwspringsecurity.entity.SalaryAccount;
import ma.enset.springangularjwspringsecurity.enums.AccountStatus;
import ma.enset.springangularjwspringsecurity.repository.BankAccountRepository;
import ma.enset.springangularjwspringsecurity.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final CustomerRepository customerRepository;
    private final BankAccountRepository bankAccountRepository;

    @Bean
    public CommandLineRunner seedData() {
        return args -> {
            if (customerRepository.count() == 0) {
                Customer alice = new Customer();
                alice.setName("Alice Martin");
                alice.setEmail("alice@example.com");
                customerRepository.save(alice);

                Customer bob = new Customer();
                bob.setName("Bob Dupont");
                bob.setEmail("bob@example.com");
                customerRepository.save(bob);

                CurrentAccount currentAccount = new CurrentAccount();
                currentAccount.setCustomer(alice);
                currentAccount.setBalance(new BigDecimal("1200.00"));
                currentAccount.setCreatedAt(LocalDateTime.now());
                currentAccount.setStatus(AccountStatus.ACTIVATED);
                currentAccount.setOverdraft(new BigDecimal("500.00"));
                bankAccountRepository.save(currentAccount);

                SalaryAccount salaryAccount = new SalaryAccount();
                salaryAccount.setCustomer(bob);
                salaryAccount.setBalance(new BigDecimal("800.00"));
                salaryAccount.setCreatedAt(LocalDateTime.now());
                salaryAccount.setStatus(AccountStatus.ACTIVATED);
                salaryAccount.setEmployer("Acme Corp");
                salaryAccount.setMonthlySalary(new BigDecimal("3500.00"));
                bankAccountRepository.save(salaryAccount);
            }
        };
    }
}
