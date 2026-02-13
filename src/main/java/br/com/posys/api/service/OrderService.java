package br.com.posys.api.service;

import br.com.posys.api.domain.enumeration.OrderStatus;
import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.insights.filter.OrderFilter;
import br.com.posys.api.domain.model.CellPhone;
import br.com.posys.api.domain.model.Order;
import br.com.posys.api.domain.model.OrderItem;
import br.com.posys.api.domain.repository.OrderRepository;
import br.com.posys.api.domain.repository.ProductRepository;
import br.com.posys.api.infra.repository.spec.OrderSpecs;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class OrderService {
    private final OrderRepository repository;
    private final UserService userService;
    private final PaymentFormService paymentFormService;
    private final StoreService storeService;
    private final CityService cityService;

    public OrderService(OrderRepository repository, UserService userService, PaymentFormService paymentFormService, StoreService storeService, ProductRepository productRepository, CityService cityService) {
        this.repository = repository;
        this.userService = userService;
        this.paymentFormService = paymentFormService;
        this.storeService = storeService;
        this.cityService = cityService;
    }

    public Page<Order> list(OrderFilter filter, Pageable pageable) {
        return repository.findAll(OrderSpecs.withFilter(filter), pageable);
    }

    public Page<Order> listSortNumbersByCellphone(OrderFilter filter, Pageable pageable) {
        var pattern = Pattern.compile("(\\d{2})(\\d{3})(\\d+)");
        var matcher = pattern.matcher(filter.getCellPhone());
        if (matcher.matches()) {
            var parte1 = matcher.group(1);
            var parte2 = matcher.group(2);
            var parte3 = matcher.group(3);
            var cellPhone = new CellPhone();

            cellPhone.setPrefix(Short.parseShort(parte1));
            cellPhone.setDdd(parte2);
            cellPhone.setNumber(Long.parseLong(parte3));
            var user = userService.findByCellPhone(cellPhone);

            if(user == null) throw new EntityNotFoundException("Nenhum pedido encontrado para o celular informado");

            filter.setStatus(OrderStatus.CONFIRMED);
            filter.setCustomerId(user.getId());
            return repository.findAll(OrderSpecs.withFilter(filter), pageable);
        } else {
            throw new BadRequestException("Celular inválido");
        }

    }

    public Order getByCode(String code) {
        return repository.findByCode(code).orElseThrow(() -> new EntityNotFoundException(
                String.format("Pedido de código %s não encontrado", code)
        ));
    }

    public List<Order> listByStatusAndPaymentIds(OrderStatus status, List<Long> paymentIds) {
        return repository.listByStatusAndPaymentIds(status, paymentIds);
    }

    public Order getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                String.format("Pedido de código %d não encontrado", id)
            ));
    }

    public Optional<Order> findByPaymentId(Long paymentId) {
        return repository.findByPaymentId(paymentId);
    }

    @Transactional
    public Order save(Order order) {
        validateOrder(order);
        calculateValues(order);
        return repository.save(order);
    }

	@Transactional
    public Order update(Order order) {
        return repository.save(order);
    }

    @Transactional
    public void confirmOrder(Long id) {
        var order = validateChangeStatus(id, OrderStatus.CONFIRMED);
        order.setConfirmedAt(OffsetDateTime.now());
    }

    @Transactional
    public void deliveryOrder(Long id) {
        var order = validateChangeStatus(id, OrderStatus.DELIVERY);
        order.setDeliveryAt(OffsetDateTime.now());
    }

    @Transactional
    public void deliveredOrder(Long id) {
        var order = validateChangeStatus(id, OrderStatus.DELIVERED);
        order.setDeliveredAt(OffsetDateTime.now());
    }

    @Transactional
    public void cancelOrder(Long id) {
        var order = validateChangeStatus(id, OrderStatus.CANCELED);
        order.setCanceledAt(OffsetDateTime.now());
    }

    @Transactional
    public void delete(@PathVariable Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch(EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                String.format("Pedido de código %d não encontrado", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                String.format("Pedido de código %d não pode ser removido, pois está em uso", id)
            );
        }
    }

    private Order validateChangeStatus(Long orderId, OrderStatus newStatus) {
        var order = getById(orderId);
        var orderStatus = order.getStatus();
        if(!orderStatus.canChangeToNewStatus(newStatus)) {
            throw new BadRequestException(
                    String.format("O status %s não pode ser alterado para %s", orderStatus.getDescription(), newStatus.getDescription())
            );
        }
        order.setStatus(newStatus);
        return order;
    }

    private void validateOrder(Order order) {
        cityService.getById(order.getDeliveryAddress().getCity().getId());
        userService.findById(order.getCustomer().getId());
        paymentFormService.getById(order.getPaymentForm().getId());
        var store = storeService.getById(order.getStore().getId());

        store.getPaymentForms().stream().filter(x -> x.getId().equals(order.getPaymentForm().getId()))
                .findFirst().orElseThrow(() -> new BadRequestException("Loja não possui forma de pagamento especificada"));

        order.setStore(store);
    }

    private void calculateValues(Order order) {
        var deliveryFee = order.getStore().getDeliveryFee();
        var subtotal = order.getItems()
                .stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setSubtotal(subtotal);
        order.setDeliveryFree(deliveryFee);
        order.setTotalValue(subtotal.add(deliveryFee));
    }

    public Boolean verifyIfItsPaid(String code) {
        var order = getByCode(code);

        return order.getStatus().equals(OrderStatus.CONFIRMED);
    }
}
