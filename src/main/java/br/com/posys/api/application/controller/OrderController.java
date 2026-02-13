package br.com.posys.api.application.controller;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.assembler.order.OrderAssembler;
import br.com.posys.api.application.dto.order.OrderDTO;
import br.com.posys.api.application.dto.order.OrderFlatDTO;
import br.com.posys.api.application.input.order.OrderRequest;
import br.com.posys.api.domain.insights.filter.OrderFilter;
import br.com.posys.api.domain.model.Order;
import br.com.posys.api.openapi.controller.OrderControllerOpenApi;
import br.com.posys.api.service.OrderService;
import br.com.posys.api.service.UserService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/orders")
public class OrderController implements OrderControllerOpenApi {
    private final OrderService service;
    private final DtoAssembler<Order, OrderDTO> orderDtoAssembler;
    private final DtoAssembler<Order, OrderFlatDTO> orderFlatDtoAssembler;
    private final OrderAssembler orderAssembler;
    private final UserService userService;

    public OrderController(OrderService service, DtoAssembler<Order, OrderDTO> orderDtoAssembler,
                           DtoAssembler<Order, OrderFlatDTO> orderFlatDtoAssembler, OrderAssembler orderAssembler,
                           UserService userService) {
        this.service = service;
        this.orderDtoAssembler = orderDtoAssembler;
        this.orderFlatDtoAssembler = orderFlatDtoAssembler;
        this.orderAssembler = orderAssembler;
        this.userService = userService;
    }

    @GetMapping
    @Override
    public ResponseEntity<Page<OrderFlatDTO>> list(OrderFilter filter, Pageable pageable) {
        var dto = orderFlatDtoAssembler.toCollectionDto(service.list(filter, pageable), OrderFlatDTO.class);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{code}")
    @Override
    public ResponseEntity<OrderDTO> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(orderDtoAssembler.toModel(service.getByCode(code), OrderDTO.class));
    }

    @PostMapping
    @Override
    public ResponseEntity<?> create(@RequestBody @Valid OrderRequest request) {
        var newOrder = orderAssembler.toDomainObject(request);
        var customer = userService.findById(1L);
        newOrder.setCustomer(customer);
        var body = service.save(newOrder);
        var location = URI.create(String.format("/api/orders/%s", body.getId()));
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}/confirm")
    @Override
    public ResponseEntity<?> confirmOrder(@PathVariable Long id) {
        service.confirmOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/delivery")
    @Override
    public ResponseEntity<?> deliveryOrder(@PathVariable Long id) {
        service.deliveryOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/delivered")
    @Override
    public ResponseEntity<?> deliveredOrder(@PathVariable Long id) {
        service.deliveredOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/cancel")
    @Override
    public ResponseEntity<?> cancelOrder(@PathVariable Long id) {
        service.cancelOrder(id);
        return ResponseEntity.noContent().build();
    }
}