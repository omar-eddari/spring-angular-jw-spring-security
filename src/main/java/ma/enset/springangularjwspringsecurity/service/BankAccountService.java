package ma.enset.springangularjwspringsecurity.service;

import ma.enset.springangularjwspringsecurity.dto.AccountOperationDTO;
import ma.enset.springangularjwspringsecurity.dto.BankAccountDTO;
import ma.enset.springangularjwspringsecurity.dto.CurrentAccountRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.OperationRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.SalaryAccountRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.TransferRequestDTO;

import java.util.List;

public interface BankAccountService {
    BankAccountDTO createCurrentAccount(CurrentAccountRequestDTO requestDTO);

    BankAccountDTO createSalaryAccount(SalaryAccountRequestDTO requestDTO);

    BankAccountDTO debit(OperationRequestDTO requestDTO);

    BankAccountDTO credit(OperationRequestDTO requestDTO);

    void transfer(TransferRequestDTO requestDTO);

    List<AccountOperationDTO> getAccountHistory(Long accountId);

    BankAccountDTO getAccount(Long accountId);

    List<BankAccountDTO> listAccounts();
}
