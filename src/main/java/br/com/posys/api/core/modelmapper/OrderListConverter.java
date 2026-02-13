package br.com.posys.api.core.modelmapper;

import br.com.posys.api.application.dto.order.OrderCountByStatus;
import br.com.posys.api.domain.model.Order;

import org.modelmapper.AbstractConverter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OrderListConverter extends AbstractConverter<List<Order>, List<OrderCountByStatus>> {
    @Override
    protected List<OrderCountByStatus> convert(List<Order> orders) {
        if(orders == null) return new ArrayList<>(0);

        var list = new ArrayList<OrderCountByStatus>();
        var groupedOrders = orders.stream().collect(Collectors.groupingBy(Order::getStatus));

        for (var entry : groupedOrders.entrySet()) {
            var aux = new OrderCountByStatus();
            aux.setStatus(entry.getKey());
            aux.setQuantity(entry.getValue().size());
            list.add(aux);
        }

        return list;
    }
}