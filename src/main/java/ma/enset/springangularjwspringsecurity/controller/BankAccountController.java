package ma.enset.springangularjwspringsecurity.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.springangularjwspringsecurity.dto.AccountOperationDTO;
import ma.enset.springangularjwspringsecurity.dto.BankAccountDTO;
import ma.enset.springangularjwspringsecurity.dto.CurrentAccountRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.OperationRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.SalaryAccountRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.TransferRequestDTO;
import ma.enset.springangularjwspringsecurity.service.BankAccountService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class BankAccountController {

    private final BankAccountService bankAccountService;

    @PostMapping("/current")
    @ResponseStatus(HttpStatus.CREATED)
    public BankAccountDTO createCurrentAccount(@Valid @RequestBody CurrentAccountRequestDTO requestDTO) {
        return bankAccountService.createCurrentAccount(requestDTO);
    }

    @PostMapping("/salary")
    @ResponseStatus(HttpStatus.CREATED)
    public BankAccountDTO createSalaryAccount(@Valid @RequestBody SalaryAccountRequestDTO requestDTO) {
        return bankAccountService.createSalaryAccount(requestDTO);
    }

    @GetMapping
    public Page<BankAccountDTO> listAccounts() {
        List<BankAccountDTO> accounts = bankAccountService.listAccounts();
        return new PageImpl<>(accounts);
    }

    @GetMapping("/{id}")
    public BankAccountDTO getAccount(@PathVariable Long id) {
        return bankAccountService.getAccount(id);
    }

    @PostMapping("/debit")
    public BankAccountDTO debit(@Valid @RequestBody OperationRequestDTO requestDTO) {
        return bankAccountService.debit(requestDTO);
    }

    @PostMapping("/credit")
    public BankAccountDTO credit(@Valid @RequestBody OperationRequestDTO requestDTO) {
        return bankAccountService.credit(requestDTO);
    }

    @PostMapping("/transfer")
    public void transfer(@Valid @RequestBody TransferRequestDTO requestDTO) {
        bankAccountService.transfer(requestDTO);
    }

    @GetMapping("/{id}/operations")
    public List<AccountOperationDTO> getOperations(@PathVariable Long id) {
        return bankAccountService.getAccountHistory(id);
    }
}
