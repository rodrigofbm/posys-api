package br.com.posys.api.core.modelmapper;

import br.com.posys.api.application.dto.address.AddressDTO;
import br.com.posys.api.application.input.order.OrderItemRequest;
import br.com.posys.api.application.input.order.OrderRequest;

import br.com.posys.api.core.storage.StorageProperties;
import br.com.posys.api.domain.model.Address;
import br.com.posys.api.domain.model.Order;
import br.com.posys.api.domain.model.OrderItem;
import br.com.posys.api.domain.model.*;
import org.modelmapper.ModelMapper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ModelMapperConfig {
    private final StorageProperties storageProperties;

    public ModelMapperConfig(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    @Bean
    public ModelMapper getModelMapper() {
        var modelMapper = new ModelMapper();

        modelMapper.getConfiguration().setAmbiguityIgnored(true);
//        modelMapper
//                .createTypeMap(Order.class, OrderDTO.class)
//                .addMapping(
//                        src -> src.getCustomer().getId(),
//                        OrderDTO::setCustomerId
//                ).addMapping(
//                        src -> src.getCustomer().getName(),
//                        OrderDTO::setCustomerName
//                ).addMapping(
//                        src -> src.getRaffle().getId(),
//                        OrderDTO::setRaffleId
//                ).addMapping(
//                        src -> src.getRaffle().getName(),
//                        OrderDTO::setRaffleName
//                ).addMapping(
//                        src -> src.getRaffle().getInscriptionFee(),
//                        OrderDTO::setUnitPrice
//                ).addMapping(
//                        src -> src.getPaymentForm().getId(),
//                        OrderDTO::setPaymentFormId
//                ).addMapping(
//                        src -> src.getCustomer().getCellPhone(),
//                        OrderDTO::setCustomerCellphone
//                ).addMapping(
//                        src -> src.getRaffle().getMaxNumbers(),
//                        OrderDTO::setRaffleMaxNumbers
//                ).addMappings(mapper -> mapper.using(new SortNumberListConverter()).map(Order::getSortNumbers, OrderDTO::setSortNumbers));

        modelMapper
                .createTypeMap(Address.class, AddressDTO.class)
                .<String>addMapping(
                        src -> src.getCity().getName(),
                        (dest, value) -> dest.setCity(value)
                ).<String>addMapping(
                        src -> src.getCity().getState().getName(),
                        (dest, value) -> dest.setState(value));

        modelMapper.createTypeMap(OrderItemRequest.class, OrderItem.class)
                .addMappings(mapper -> mapper.skip(OrderItem::setId));
        modelMapper.createTypeMap(OrderRequest.class, Order.class).addMappings(mapper -> mapper.skip(Order::setId));

        return modelMapper;
    }
}
