package ma.enset.springangularjwspringsecurity.repository;

import ma.enset.springangularjwspringsecurity.entity.AccountOperation;
import ma.enset.springangularjwspringsecurity.entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountOperationRepository extends JpaRepository<AccountOperation, Long> {
    List<AccountOperation> findByBankAccountOrderByOperationDateDesc(BankAccount bankAccount);
}
