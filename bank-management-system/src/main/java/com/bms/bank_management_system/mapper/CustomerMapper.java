package com.bms.bank_management_system.mapper;

import com.bms.bank_management_system.entity.Customer;
import com.bms.bank_management_system.entity.CustomerAddress;
import com.bms.bank_management_system.requestDto.CustomerCreateRequest;
import com.bms.bank_management_system.responseDto.CustomerAddressResponse;
import com.bms.bank_management_system.responseDto.CustomerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    Customer toEntity(CustomerCreateRequest request);
    @Mapping(source = "customerAddress", target = "address")
    CustomerResponse toResponse(Customer customer);

    CustomerAddress toAddressEntity(CustomerCreateRequest request);

    CustomerAddressResponse toAddressResponse(CustomerAddress address);
}

