package br.com.posys.api.domain.dto;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class PixPaymentResponseDTO {
    private Long id;
    private Long raffleId;
    private String status;
    private String detail;
    private String qrCodeBase64;
    private String qrCode;
    private String orderCode;
    private OffsetDateTime dateOfExpiration;
    private List<Integer> sortNumbers = new ArrayList<>();

    public PixPaymentResponseDTO(
            Long id,
            String status,
            String detail,
            String qrCodeBase64,
            String qrCode,
            OffsetDateTime dateOfExpiration) {
        this.id = id;
        this.status = status;
        this.detail = detail;
        this.qrCodeBase64 = qrCodeBase64;
        this.qrCode = qrCode;
        this.dateOfExpiration = dateOfExpiration;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public String getQrCodeBase64() {
        return qrCodeBase64;
    }

    public void setQrCodeBase64(String qrCodeBase64) {
        this.qrCodeBase64 = qrCodeBase64;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public OffsetDateTime getDateOfExpiration() {
        return dateOfExpiration;
    }

    public void setDateOfExpiration(OffsetDateTime dateOfExpiration) {
        this.dateOfExpiration = dateOfExpiration;
    }

    public List<Integer> getSortNumbers() {
        return sortNumbers;
    }

    public void setSortNumbers(List<Integer> sortNumbers) {
        this.sortNumbers = sortNumbers;
    }

    public Long getRaffleId() {
        return raffleId;
    }

    public void setRaffleId(Long raffleId) {
        this.raffleId = raffleId;
    }
}
