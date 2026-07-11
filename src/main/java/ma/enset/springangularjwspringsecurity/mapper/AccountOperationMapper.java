package ma.enset.springangularjwspringsecurity.mapper;

import ma.enset.springangularjwspringsecurity.dto.AccountOperationDTO;
import ma.enset.springangularjwspringsecurity.entity.AccountOperation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountOperationMapper {
    @Mapping(target = "bankAccountId", source = "bankAccount.id")
    AccountOperationDTO toDto(AccountOperation operation);
}
