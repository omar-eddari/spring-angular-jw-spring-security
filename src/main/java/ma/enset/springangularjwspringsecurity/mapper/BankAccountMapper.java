package ma.enset.springangularjwspringsecurity.mapper;

import ma.enset.springangularjwspringsecurity.dto.BankAccountDTO;
import ma.enset.springangularjwspringsecurity.dto.CurrentAccountDTO;
import ma.enset.springangularjwspringsecurity.dto.SalaryAccountDTO;
import ma.enset.springangularjwspringsecurity.entity.BankAccount;
import ma.enset.springangularjwspringsecurity.entity.CurrentAccount;
import ma.enset.springangularjwspringsecurity.entity.SalaryAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BankAccountMapper {
    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "type", expression = "java(entity.getClass().getSimpleName().replace(\"Account\", \"\").toUpperCase())")
    BankAccountDTO toDto(BankAccount entity);

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "type", expression = "java(entity.getClass().getSimpleName().replace(\"Account\", \"\").toUpperCase())")
    CurrentAccountDTO toCurrentAccountDto(CurrentAccount entity);

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "type", expression = "java(entity.getClass().getSimpleName().replace(\"Account\", \"\").toUpperCase())")
    SalaryAccountDTO toSalaryAccountDto(SalaryAccount entity);
}
