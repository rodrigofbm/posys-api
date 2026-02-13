package br.com.posys.api.infra.usecase;

import br.com.posys.api.core.payment.PaymentProperties;
import br.com.posys.api.domain.dto.PixPaymentDTO;
import br.com.posys.api.domain.dto.PixPaymentResponseDTO;
import br.com.posys.api.domain.usecase.Payment;

import com.mercadopago.MercadoPagoConfig;
import com.mercadopago.client.common.IdentificationRequest;
import com.mercadopago.client.payment.PaymentClient;
import com.mercadopago.client.payment.PaymentCreateRequest;
import com.mercadopago.client.payment.PaymentPayerRequest;
import com.mercadopago.core.MPRequestOptions;
import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;

import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;

@Service
public class MercadoPagoPayment implements Payment {
    private final PaymentProperties paymentProperties;

    public MercadoPagoPayment(PaymentProperties paymentProperties) {
        this.paymentProperties = paymentProperties;
    }

    @Override
    public PixPaymentResponseDTO processPayment(PixPaymentDTO pixPaymentDTO) {
        try {
            var currentDateTime = OffsetDateTime.now(ZoneOffset.UTC);
            var dateOfExpiration = currentDateTime.plusMinutes(5);

            MercadoPagoConfig.setAccessToken(paymentProperties.getAccessToken());
            var customHeaders = new HashMap<String, String>();
            customHeaders.put("x-idempotency-key", pixPaymentDTO.getOrderCode());

            var requestOptions = MPRequestOptions.builder()
                    .customHeaders(customHeaders)
                    .build();

            var paymentClient = new PaymentClient();
            var paymentCreateRequest =
                PaymentCreateRequest.builder()
                    .transactionAmount(pixPaymentDTO.getTransactionAmount())
                    .description(pixPaymentDTO.getProductDescription())
                    .paymentMethodId("pix")
                    .dateOfExpiration(dateOfExpiration)
                    .payer(
                        PaymentPayerRequest.builder()
                            .email(pixPaymentDTO.getPayer().getEmail())
                            .firstName(pixPaymentDTO.getPayer().getFirstName())
                            .identification(
                                IdentificationRequest.builder()
                                    .type("CPF")
                                    .number(pixPaymentDTO.getPayer().getPayerCpf())
                                    .build())
                            .build())
                    .build();

            var createdPayment = paymentClient.create(paymentCreateRequest, requestOptions);

            return new PixPaymentResponseDTO(
                createdPayment.getId(),
                String.valueOf(createdPayment.getStatus()),
                createdPayment.getStatusDetail(),
                createdPayment.getPointOfInteraction().getTransactionData().getQrCodeBase64(),
                createdPayment.getPointOfInteraction().getTransactionData().getQrCode(),
                dateOfExpiration);
        } catch (MPApiException ex) {
            System.out.printf(
                    "MercadoPago Error. Status: %s, Content: %s%n",
                    ex.getApiResponse().getStatusCode(), ex.getApiResponse().getContent());
            throw new RuntimeException(ex.getApiResponse().getContent());
        } catch (MPException exception) {
            System.out.println(exception.getMessage());
            throw new RuntimeException(exception.getMessage());
        }
    }
}
