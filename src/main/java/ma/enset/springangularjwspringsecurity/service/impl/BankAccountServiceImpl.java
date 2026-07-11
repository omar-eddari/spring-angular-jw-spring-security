package ma.enset.springangularjwspringsecurity.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.enset.springangularjwspringsecurity.dto.AccountOperationDTO;
import ma.enset.springangularjwspringsecurity.dto.BankAccountDTO;
import ma.enset.springangularjwspringsecurity.dto.CurrentAccountRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.OperationRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.SalaryAccountRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.TransferRequestDTO;
import ma.enset.springangularjwspringsecurity.entity.AccountOperation;
import ma.enset.springangularjwspringsecurity.entity.BankAccount;
import ma.enset.springangularjwspringsecurity.entity.CurrentAccount;
import ma.enset.springangularjwspringsecurity.entity.Customer;
import ma.enset.springangularjwspringsecurity.entity.SalaryAccount;
import ma.enset.springangularjwspringsecurity.enums.AccountStatus;
import ma.enset.springangularjwspringsecurity.enums.OperationType;
import ma.enset.springangularjwspringsecurity.exception.BankAccountNotFoundException;
import ma.enset.springangularjwspringsecurity.exception.BalanceNotSufficientException;
import ma.enset.springangularjwspringsecurity.exception.CustomerNotFoundException;
import ma.enset.springangularjwspringsecurity.mapper.AccountOperationMapper;
import ma.enset.springangularjwspringsecurity.mapper.BankAccountMapper;
import ma.enset.springangularjwspringsecurity.repository.AccountOperationRepository;
import ma.enset.springangularjwspringsecurity.repository.BankAccountRepository;
import ma.enset.springangularjwspringsecurity.repository.CustomerRepository;
import ma.enset.springangularjwspringsecurity.service.BankAccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final CustomerRepository customerRepository;
    private final AccountOperationRepository accountOperationRepository;
    private final BankAccountMapper bankAccountMapper;
    private final AccountOperationMapper accountOperationMapper;

    @Override
    @Transactional
    public BankAccountDTO createCurrentAccount(CurrentAccountRequestDTO requestDTO) {
        Customer customer = customerRepository.findById(requestDTO.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + requestDTO.getCustomerId()));

        CurrentAccount account = new CurrentAccount();
        account.setCustomer(customer);
        account.setBalance(requestDTO.getInitialBalance());
        account.setCreatedAt(LocalDateTime.now());
        account.setStatus(AccountStatus.ACTIVATED);
        account.setOverdraft(requestDTO.getOverdraft());
        return bankAccountMapper.toCurrentAccountDto(bankAccountRepository.save(account));
    }

    @Override
    @Transactional
    public BankAccountDTO createSalaryAccount(SalaryAccountRequestDTO requestDTO) {
        Customer customer = customerRepository.findById(requestDTO.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + requestDTO.getCustomerId()));

        SalaryAccount account = new SalaryAccount();
        account.setCustomer(customer);
        account.setBalance(requestDTO.getInitialBalance());
        account.setCreatedAt(LocalDateTime.now());
        account.setStatus(AccountStatus.ACTIVATED);
        account.setEmployer(requestDTO.getEmployer());
        account.setMonthlySalary(requestDTO.getMonthlySalary());
        return bankAccountMapper.toSalaryAccountDto(bankAccountRepository.save(account));
    }

    @Override
    @Transactional
    public BankAccountDTO debit(OperationRequestDTO requestDTO) {
        BankAccount account = bankAccountRepository.findById(requestDTO.getAccountId())
                .orElseThrow(() -> new BankAccountNotFoundException("Bank account not found with id: " + requestDTO.getAccountId()));

        BigDecimal amount = requestDTO.getAmount();
        BigDecimal availableBalance = account.getBalance();
        if (account instanceof CurrentAccount currentAccount) {
            availableBalance = availableBalance.add(currentAccount.getOverdraft());
        }

        if (availableBalance.compareTo(amount) < 0) {
            throw new BalanceNotSufficientException("Insufficient balance for debit");
        }

        account.setBalance(account.getBalance().subtract(amount));
        createOperation(account, amount, OperationType.DEBIT, requestDTO.getDescription());
        return bankAccountMapper.toDto(bankAccountRepository.save(account));
    }

    @Override
    @Transactional
    public BankAccountDTO credit(OperationRequestDTO requestDTO) {
        BankAccount account = bankAccountRepository.findById(requestDTO.getAccountId())
                .orElseThrow(() -> new BankAccountNotFoundException("Bank account not found with id: " + requestDTO.getAccountId()));

        account.setBalance(account.getBalance().add(requestDTO.getAmount()));
        createOperation(account, requestDTO.getAmount(), OperationType.CREDIT, requestDTO.getDescription());
        return bankAccountMapper.toDto(bankAccountRepository.save(account));
    }

    @Override
    @Transactional
    public void transfer(TransferRequestDTO requestDTO) {
        BankAccount source = bankAccountRepository.findById(requestDTO.getSourceAccountId())
                .orElseThrow(() -> new BankAccountNotFoundException("Bank account not found with id: " + requestDTO.getSourceAccountId()));
        BankAccount target = bankAccountRepository.findById(requestDTO.getTargetAccountId())
                .orElseThrow(() -> new BankAccountNotFoundException("Bank account not found with id: " + requestDTO.getTargetAccountId()));

        BigDecimal amount = requestDTO.getAmount();
        BigDecimal availableBalance = source.getBalance();
        if (source instanceof CurrentAccount currentAccount) {
            availableBalance = availableBalance.add(currentAccount.getOverdraft());
        }

        if (availableBalance.compareTo(amount) < 0) {
            throw new BalanceNotSufficientException("Insufficient balance for transfer");
        }

        source.setBalance(source.getBalance().subtract(amount));
        target.setBalance(target.getBalance().add(amount));
        createOperation(source, amount, OperationType.DEBIT, "Transfer to account " + target.getId());
        createOperation(target, amount, OperationType.CREDIT, "Transfer from account " + source.getId());
        bankAccountRepository.save(source);
        bankAccountRepository.save(target);
    }

    @Override
    public List<AccountOperationDTO> getAccountHistory(Long accountId) {
        BankAccount account = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new BankAccountNotFoundException("Bank account not found with id: " + accountId));
        return accountOperationRepository.findByBankAccountOrderByOperationDateDesc(account).stream()
                .map(accountOperationMapper::toDto)
                .toList();
    }

    @Override
    public BankAccountDTO getAccount(Long accountId) {
        return bankAccountRepository.findById(accountId)
                .map(bankAccountMapper::toDto)
                .orElseThrow(() -> new BankAccountNotFoundException("Bank account not found with id: " + accountId));
    }

    @Override
    public List<BankAccountDTO> listAccounts() {
        return bankAccountRepository.findAll().stream()
                .map(bankAccountMapper::toDto)
                .toList();
    }

    private void createOperation(BankAccount account, BigDecimal amount, OperationType type, String description) {
        AccountOperation operation = new AccountOperation();
        operation.setBankAccount(account);
        operation.setAmount(amount);
        operation.setType(type);
        operation.setOperationDate(LocalDateTime.now());
        operation.setDescription(description);
        accountOperationRepository.save(operation);
    }
}
