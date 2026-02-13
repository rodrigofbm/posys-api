package br.com.posys.api.service;

import br.com.posys.api.application.input.payment.MercadoPagoPaymentRequest;
import br.com.posys.api.core.payment.PaymentProperties;
import br.com.posys.api.domain.enumeration.OrderStatus;
import br.com.posys.api.domain.model.Order;
import br.com.posys.api.infra.dto.payment.MercadoPagoPaymentResponse;
import br.com.posys.api.infra.dto.payment.MercadoPagoResponse;
import br.com.posys.api.infra.usecase.RemoteHttpClient;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;

@Service
public class PaymentOrderService {

    private final RemoteHttpClient httpClient;
    private final PaymentProperties paymentProperties;
    private final OrderService orderService;

    public PaymentOrderService(
            RemoteHttpClient httpClient,
            PaymentProperties paymentProperties,
            OrderService orderService) {
        this.httpClient = httpClient;
        this.paymentProperties = paymentProperties;
        this.orderService = orderService;
    }

    public void processWebHook(MercadoPagoPaymentRequest request) {
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(paymentProperties.getAccessToken());
        var response = (httpClient.addHeaders(headers).request(null).get("https://api.mercadopago.com/v1/payments/"+request.data.id, MercadoPagoResponse.class)).getBody();

        var order = orderService.findByPaymentId(response.getId());
        if(order.isEmpty()) return;

        switch (response.getStatus()) {
            case "approved":
                //orderSortNumberService.confirmOrder(order.get().getId());
                break;
            case "cancelled":
            case "refunded":
                //orderSortNumberService.cancelOrder(order.get().getId());
                break;
        }
    }

    public void updateNotPaidStatusByPaymentIdAndCreatedDate() {
        var headers = new HttpHeaders();
        var paymentIdsToCancel = new ArrayList<Long>();
        var paymentIdsToApprove = new ArrayList<Long>();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(paymentProperties.getAccessToken());
        var limit = 10;
        var offset = 0;
        var page = 0;
        var url = String.format("https://api.mercadopago.com/v1/payments/search?sort=date_created&criteria=desc&range=date_created&end_date=NOW&begin_date=NOW-1DAYS&offset=%d&limit=%d", offset, limit);
        do {
            var response = (httpClient.addHeaders(headers).request(null).get(url, MercadoPagoPaymentResponse.class)).getBody();
            var totalPages = Math.ceil((double) response.getPaging().getTotal() / limit);

            for (var result : response.getResults()) {
                if(result.getDate_of_expiration().isBefore(OffsetDateTime.now()) && !result.getStatus().equals("approved")) {
                    paymentIdsToCancel.add(result.getId());
                }
            }

            for (var result : response.getResults()) {
                if(result.getStatus().equals("approved")) {
                    paymentIdsToApprove.add(result.getId());
                }
            }

            page++;

            if(totalPages == page) break;
            offset = ((int)totalPages - 1) * limit;
            url = String.format("https://api.mercadopago.com/v1/payments/search?sort=date_created&criteria=desc&range=date_created&end_date=NOW&begin_date=NOW-1DAYS&offset=%d&limit=%d", offset, limit);
        } while (true);

        var orders = orderService.listByStatusAndPaymentIds(OrderStatus.CREATED, paymentIdsToApprove);
        for (Order order : orders) {
            try {
                //orderSortNumberService.confirmOrder(order.getId());
            } catch (RuntimeException e) {
                // IGNORE
            }
        }

        orders = orderService.listByStatusAndPaymentIds(OrderStatus.CREATED, paymentIdsToCancel);
        for (Order order : orders) {
            try {
                //orderSortNumberService.cancelOrder(order.getId());
            } catch (RuntimeException e) {
                // IGNORE
            }
        }
    }
}
