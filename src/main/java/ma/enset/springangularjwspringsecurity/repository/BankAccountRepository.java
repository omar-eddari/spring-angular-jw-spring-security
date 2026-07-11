package ma.enset.springangularjwspringsecurity.repository;

import ma.enset.springangularjwspringsecurity.entity.BankAccount;
import ma.enset.springangularjwspringsecurity.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    List<BankAccount> findByCustomer(Customer customer);
}
