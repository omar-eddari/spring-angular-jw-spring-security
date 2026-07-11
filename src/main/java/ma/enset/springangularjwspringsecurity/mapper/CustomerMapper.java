package ma.enset.springangularjwspringsecurity.mapper;

import ma.enset.springangularjwspringsecurity.dto.CustomerDTO;
import ma.enset.springangularjwspringsecurity.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDTO toDto(Customer customer);

    Customer toEntity(CustomerDTO customerDTO);

    void updateEntityFromDto(CustomerDTO dto, @MappingTarget Customer entity);
}
