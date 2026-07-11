package ma.enset.springangularjwspringsecurity.repository;

import ma.enset.springangularjwspringsecurity.entity.AccountOperation;
import ma.enset.springangularjwspringsecurity.entity.CurrentAccount;
import ma.enset.springangularjwspringsecurity.entity.Customer;
import ma.enset.springangularjwspringsecurity.enums.AccountStatus;
import ma.enset.springangularjwspringsecurity.enums.OperationType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Autowired
    private AccountOperationRepository accountOperationRepository;

    @Test
    void shouldPersistCustomerWithAccountsAndOperations() {
        Customer customer = new Customer();
        customer.setName("Alice Martin");
        customer.setEmail("alice@example.com");

        Customer savedCustomer = customerRepository.save(customer);

        CurrentAccount account = new CurrentAccount();
        account.setBalance(new BigDecimal("1500.00"));
        account.setStatus(AccountStatus.ACTIVATED);
        account.setCustomer(savedCustomer);
        account.setOverdraft(new BigDecimal("500.00"));

        CurrentAccount savedAccount = bankAccountRepository.save(account);

        AccountOperation operation = new AccountOperation();
        operation.setAmount(new BigDecimal("200.00"));
        operation.setOperationDate(LocalDateTime.now());
        operation.setType(OperationType.CREDIT);
        operation.setDescription("Initial deposit");
        operation.setBankAccount(savedAccount);
        accountOperationRepository.save(operation);

        savedCustomer.getAccounts().add(savedAccount);
        customerRepository.save(savedCustomer);

        Customer reloadedCustomer = customerRepository.findById(savedCustomer.getId()).orElseThrow();
        assertThat(reloadedCustomer.getAccounts()).hasSize(1);
        assertThat(reloadedCustomer.getAccounts().iterator().next().getId()).isEqualTo(savedAccount.getId());

        List<AccountOperation> operations = accountOperationRepository.findByBankAccountOrderByOperationDateDesc(savedAccount);
        assertThat(operations).hasSize(1);
        assertThat(operations.get(0).getDescription()).isEqualTo("Initial deposit");

        var byEmail = customerRepository.findByEmail("alice@example.com");
        assertThat(byEmail).isPresent();
        assertThat(byEmail.get().getEmail()).isEqualTo("alice@example.com");
    }
}
